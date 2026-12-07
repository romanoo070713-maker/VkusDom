const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ADMIN_UID = "admin_roman_uid";
const ADMIN_EMAIL = "roman.oo070713@gmail.com";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";
const CHARLIE_UID = "charlie_789";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write personal recipes or chat resources", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const past = new Date(Date.now() - 2000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("folders").get());
  await assertFails(unauthDb.collection("tagClaims").doc("alice").get());
  await assertFails(unauthDb.collection("chatProfiles").doc(ALICE_UID).get());
  await assertFails(unauthDb.collection("chats").where("memberUids", "array-contains", ALICE_UID).get());

  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("folders").doc("fav").set({
      userId: ALICE_UID,
      name: "Избранное",
      colorHex: "#0B8A70",
      iconName: "favorite",
      defaultFolder: true,
      createdAt: past,
      updatedAt: past,
    })
  );
});

test("Authenticated owner: folder, recipeNotes, and customRecipes CRUD", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("folders").doc("favorites_default").set({
      userId: ALICE_UID,
      name: "Избранное",
      colorHex: "#0B8A70",
      iconName: "favorite",
      defaultFolder: true,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("recipeNotes").doc("borscht").set({
      userId: ALICE_UID,
      recipeId: "borscht",
      favorite: true,
      folderIds: ["favorites_default"],
      personalNote: "С чесночными пампушками",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("customRecipes").doc("soup1").set({
      userId: ALICE_UID,
      title: "Тыквенный крем-суп",
      category: "soups",
      description: "Нежный осенний суп.",
      cookMinutes: 25,
      servings: 4,
      ingredients: ["Тыква 500 г", "Сливки 150 мл"],
      steps: ["Запеките тыкву и пробейте блендером."],
      createdAt: created,
      updatedAt: created,
    })
  );
});

test("User @tag claiming, anti-hijack uniqueness, and zero-trust subscription enforcement", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const spoofAdminDb = testEnv.authenticatedContext("spoof_uid", {
    email: ADMIN_EMAIL,
    email_verified: false,
  }).firestore();
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();
  const now = new Date(Date.now() - 5000);

  // Alice cannot self-grant subscription or premium nickColorHex/badgeKey on create
  await assertFails(
    aliceDb.collection("chatProfiles").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Алиса",
      avatarInitial: "А",
      handle: "",
      inviteCode: "VKALICE1",
      subscribed: true,
      nickColorHex: "#FF375F",
      badgeKey: "wink",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Alice creates valid default profile + claims @alice_chef atomically
  const aliceBatch = aliceDb.batch();
  aliceBatch.set(aliceDb.collection("tagClaims").doc("alice_chef"), {
    userId: ALICE_UID,
    handle: "alice_chef",
    displayName: "Алиса",
    avatarInitial: "А",
    createdAt: now,
    updatedAt: now,
  });
  aliceBatch.set(aliceDb.collection("chatProfiles").doc(ALICE_UID), {
    userId: ALICE_UID,
    displayName: "Алиса",
    avatarInitial: "А",
    handle: "alice_chef",
    inviteCode: "VKALICE1",
    subscribed: false,
    nickColorHex: "",
    badgeKey: "",
    createdAt: now,
    updatedAt: now,
  });
  await assertSucceeds(aliceBatch.commit());

  // Bob cannot list tagClaims or hijack Alice's @alice_chef tag or read Alice's profile
  await assertFails(bobDb.collection("tagClaims").get());
  await assertFails(bobDb.collection("chatProfiles").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("tagClaims").doc("alice_chef").set({
      userId: BOB_UID,
      handle: "alice_chef",
      displayName: "Боб",
      avatarInitial: "Б",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Alice cannot self-upgrade subscribed=true or set colored nick before subscription
  await assertFails(
    aliceDb.collection("chatProfiles").doc(ALICE_UID).update({
      subscribed: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );
  await assertFails(
    aliceDb.collection("chatProfiles").doc(ALICE_UID).update({
      nickColorHex: "#0A84FF",
      badgeKey: "star_smile",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Email spoofing (unverified admin email) MUST FAIL granting subscription
  await assertFails(
    spoofAdminDb.collection("chatProfiles").doc(ALICE_UID).update({
      subscribed: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Verified admin looks up @alice_chef via tagClaims and grants subscription
  await assertSucceeds(adminDb.collection("tagClaims").doc("alice_chef").get());
  await assertSucceeds(
    adminDb.collection("chatProfiles").doc(ALICE_UID).update({
      subscribed: true,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Now subscribed Alice CAN pick colored nick & vector smiley badge
  await assertSucceeds(
    aliceDb.collection("chatProfiles").doc(ALICE_UID).update({
      nickColorHex: "#FF375F",
      badgeKey: "chef_smile",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});

test("Subscription-gated super-safe group chat: non-subscriber blocked; subscriber group + voice + chunked video circles succeed", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const charlieDb = testEnv.authenticatedContext(CHARLIE_UID).firestore();
  const now = new Date(Date.now() - 10000);

  // Seed Alice (subscribed) and Bob (subscribed) and Charlie (NOT subscribed)
  await testEnv.withSecurityRulesDisabled(async (ctx) => {
    const db = ctx.firestore();
    await db.collection("chatProfiles").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Алиса",
      avatarInitial: "А",
      handle: "alice_cook",
      inviteCode: "VKALICE1",
      subscribed: true,
      nickColorHex: "#FF375F",
      badgeKey: "chef_smile",
      createdAt: now,
      updatedAt: now,
    });
    await db.collection("chatProfiles").doc(BOB_UID).set({
      userId: BOB_UID,
      displayName: "Боб",
      avatarInitial: "Б",
      handle: "bob_bake",
      inviteCode: "VKBOB002",
      subscribed: true,
      nickColorHex: "#0A84FF",
      badgeKey: "cool_shades",
      createdAt: now,
      updatedAt: now,
    });
    await db.collection("chatProfiles").doc(CHARLIE_UID).set({
      userId: CHARLIE_UID,
      displayName: "Чарли",
      avatarInitial: "Ч",
      handle: "charlie_free",
      inviteCode: "VKCHAR3",
      subscribed: false,
      nickColorHex: "",
      badgeKey: "",
      createdAt: now,
      updatedAt: now,
    });
  });

  // Unsubscribed Charlie CANNOT create a group chat or read invite codes
  await assertFails(
    charlieDb.collection("chats").doc("charlie_room").set({
      title: "Чат без подписки",
      roomType: "group",
      creatorId: CHARLIE_UID,
      joinCode: "FREE99",
      memberUids: [CHARLIE_UID],
      lastMessageText: "",
      lastMessageType: "none",
      lastSenderName: "",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Alice creates a Group + Invite atomically
  const createBatch = aliceDb.batch();
  const chatRef = aliceDb.collection("chats").doc("group_baking_1");
  createBatch.set(chatRef, {
    title: "Группа: Выпечка",
    roomType: "group",
    creatorId: ALICE_UID,
    joinCode: "BAKE88",
    memberUids: [ALICE_UID],
    lastMessageText: "",
    lastMessageType: "none",
    lastSenderName: "",
    createdAt: now,
    updatedAt: now,
  });
  createBatch.set(aliceDb.collection("chatInvites").doc("BAKE88"), {
    chatId: "group_baking_1",
    title: "Группа: Выпечка",
    creatorId: ALICE_UID,
    createdAt: now,
    updatedAt: now,
  });
  await assertSucceeds(createBatch.commit());

  // Charlie cannot join even with the joinCode because he has no subscription
  await assertFails(charlieDb.collection("chatInvites").doc("BAKE88").get());
  await assertFails(
    charlieDb.collection("chats").doc("group_baking_1").update({
      memberUids: [ALICE_UID, CHARLIE_UID],
      updatedAt: new Date(Date.now() - 4000),
    })
  );

  // Subscribed Bob joins the group via invite
  await assertSucceeds(bobDb.collection("chatInvites").doc("BAKE88").get());
  await assertSucceeds(
    bobDb.collection("chats").doc("group_baking_1").update({
      memberUids: [ALICE_UID, BOB_UID],
      updatedAt: new Date(Date.now() - 3000),
    })
  );

  // Alice sends message with colored nick + vector smiley + chunked video circle
  const msgBatch = aliceDb.batch();
  const msgRef = chatRef.collection("messages").doc("msg_v1");
  const msgTime = new Date(Date.now() - 2000);
  msgBatch.set(msgRef, {
    chatId: "group_baking_1",
    senderId: ALICE_UID,
    senderName: "Алиса",
    senderHandle: "alice_cook",
    senderInitial: "А",
    senderColorHex: "#FF375F",
    senderBadgeKey: "chef_smile",
    memberUids: [ALICE_UID, BOB_UID],
    type: "video_circle",
    text: "",
    mediaMime: "video/mp4",
    durationSec: 7,
    chunkCount: 1,
    inlineMediaBase64: "",
    waveform: [],
    recipeId: "",
    recipeTitle: "",
    createdAt: msgTime,
    updatedAt: msgTime,
  });
  msgBatch.set(msgRef.collection("chunks").doc("chunk_0"), {
    chatId: "group_baking_1",
    messageId: "msg_v1",
    senderId: ALICE_UID,
    memberUids: [ALICE_UID, BOB_UID],
    chunkIndex: 0,
    totalChunks: 1,
    data: "AAAAIGZ0eXBpc29tAAACAGlzb21pc28yYXZjMW1wNDE=",
    createdAt: msgTime,
  });
  msgBatch.update(chatRef, {
    lastMessageText: "Видеокружок · 0:07",
    lastMessageType: "video_circle",
    lastSenderName: "Алиса",
    updatedAt: msgTime,
  });
  await assertSucceeds(msgBatch.commit());
});
