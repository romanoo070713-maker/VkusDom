package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeSeed {
    private val coreRecipes: List<RecipeItem> = listOf(
        // ЗАВТРАКИ
        RecipeItem(
            id = "syrniki_vanilla",
            title = "Нежные сырники с ванилью",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Воздушные творожные сырники с золотистой корочкой и ароматом натуральной ванили.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 340,
            imageKey = "table",
            ingredients = listOf(
                "Творог 9% — 350 г",
                "Яйцо куриное — 1 шт",
                "Мука пшеничная — 3 ст. л.",
                "Сахар — 2 ст. л.",
                "Ванильный сахар — 1 ч. л.",
                "Масло сливочное — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Протрите творог через сито или разомните вилкой до однородности."),
                RecipeStep(2, "Смешайте творог с яйцом, сахаром, ванилью и 2 ст. л. муки."),
                RecipeStep(3, "Сформируйте шайбочки, обваляйте в оставшейся муке."),
                RecipeStep(4, "Обжаривайте на слабом огне под крышкой с двух сторон до румяной корочки.", timerMinutes = 8)
            )
        ),
        RecipeItem(
            id = "avocado_toast_poached",
            title = "Тост с авокадо и яйцом пашот",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.USA,
            description = "Хрустящий ремесленный хлеб, кремовый мусс из авокадо с лаймом и шелковистое яйцо пашот.",
            cookMinutes = 12,
            servings = 2,
            difficulty = "Легко",
            calories = 390,
            imageKey = "table",
            ingredients = listOf(
                "Хлеб на закваске — 2 ломтика",
                "Авокадо спелый — 1 шт",
                "Яйца куриные — 2 шт",
                "Лайм — 0.5 шт",
                "Микрозелень — 15 г",
                "Оливковое масло — 1 ст. л.",
                "Соль и хлопья чили — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Подсушите ломтики хлеба на сухой сковороде или в тостере.", timerMinutes = 3),
                RecipeStep(2, "Разомните авокадо с соком лайма, солью и каплей оливкового масла."),
                RecipeStep(3, "Доведите воду до лёгкого кипения и варите яйца пашот в воронке.", timerMinutes = 3),
                RecipeStep(4, "Выложите крем из авокадо на тост, сверху яйцо, микрозелень и чили.")
            )
        ),
        RecipeItem(
            id = "oatmeal_berry_chia",
            title = "Овсянка с чиа и голубикой",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.USA,
            description = "Кремовая утренняя каша на миндальном молоке с мёдом, семенами чиа и свежими ягодами.",
            cookMinutes = 10,
            servings = 1,
            difficulty = "Легко",
            calories = 310,
            imageKey = "bowl",
            ingredients = listOf(
                "Овсяные хлопья — 60 г",
                "Молоко миндальное или коровье — 220 мл",
                "Семена чиа — 1 ст. л.",
                "Голубика — 60 г",
                "Мёд — 1 ст. л.",
                "Грецкие орехи — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Залейте хлопья молоком и доведите до кипения на среднем огне."),
                RecipeStep(2, "Уменьшите огонь и томите до кремовой консистенции, помешивая.", timerMinutes = 6),
                RecipeStep(3, "Добавьте чиа и дайте настояться под крышкой.", timerMinutes = 2),
                RecipeStep(4, "Украсьте голубикой, орехами и полейте мёдом.")
            )
        ),

        // СУПЫ
        RecipeItem(
            id = "borscht_classic",
            title = "Домашний борщ со сметаной",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Насыщенный рубиновый суп с говяжьим бульоном, карамелизованной свёклой и свежим укропом.",
            cookMinutes = 55,
            servings = 6,
            difficulty = "Средне",
            calories = 280,
            imageKey = "soup",
            ingredients = listOf(
                "Говядина на кости — 500 г",
                "Свёкла — 2 шт",
                "Картофель — 3 шт",
                "Капуста белокочанная — 300 г",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Томатная паста — 2 ст. л.",
                "Укроп, чеснок, сметана — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите говядину на медленном огне, снимая пену.", timerMinutes = 35),
                RecipeStep(2, "Добавьте в бульон нарезанный картофель и нашинкованную капусту.", timerMinutes = 10),
                RecipeStep(3, "Пассеруйте лук, морковь и тёртую свёклу с томатной пастой на сковороде.", timerMinutes = 8),
                RecipeStep(4, "Переложите зажарку в кастрюлю, добавьте чеснок и дайте настояться под крышкой.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "pumpkin_ginger_cream",
            title = "Крем-суп из тыквы с имбирём",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.AUSTRIA,
            description = "Бархатный согревающий суп из запечённой тыквы с кокосовыми сливками и тыквенными семечками.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 240,
            imageKey = "soup",
            ingredients = listOf(
                "Тыква — 700 г",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Свежий имбирь — 15 г",
                "Сливки 20% или кокосовые — 150 мл",
                "Овощной бульон — 500 мл",
                "Тыквенные семечки — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте лук, морковь и тёртый имбирь в кастрюле с толстым дном.", timerMinutes = 5),
                RecipeStep(2, "Добавьте кубики тыквы и горячий бульон, варите до мягкости.", timerMinutes = 20),
                RecipeStep(3, "Пюрируйте суп блендером, влейте сливки и прогрейте.", timerMinutes = 3),
                RecipeStep(4, "Подавайте с подсушенными семечками и зеленью.")
            )
        ),
        RecipeItem(
            id = "tom_yum_shrimp",
            title = "Пряный Том Ям с креветками",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.THAILAND,
            description = "Ароматный тайский суп с лемонграссом, грибами, томатами черри и нежными креветками.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Средне",
            calories = 290,
            imageKey = "soup",
            ingredients = listOf(
                "Креветки очищенные — 300 г",
                "Кокосовое молоко — 200 мл",
                "Бульон куриный — 600 мл",
                "Паста Том Ям — 2 ст. л.",
                "Шампиньоны — 150 г",
                "Томаты черри — 120 г",
                "Лайм, кинза, имбирь — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Доведите бульон до кипения, добавьте пасту Том Ям и ломтики имбиря.", timerMinutes = 4),
                RecipeStep(2, "Выложите нарезанные грибы и половинки черри, варите на среднем огне.", timerMinutes = 5),
                RecipeStep(3, "Влейте кокосовое молоко и добавьте креветки, готовьте до розового цвета.", timerMinutes = 3),
                RecipeStep(4, "Снимите с огня, выжмите сок лайма и посыпьте свежей кинзой.")
            )
        ),

        // ОСНОВНЫЕ БЛЮДА
        RecipeItem(
            id = "salmon_poke_pasta",
            title = "Боул с лососем, эдамаме и пастой",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.JAPAN,
            description = "Яркий сбалансированный боул с нежным лососем, зелёным эдамаме, авокадо и кунжутным соусом.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 520,
            imageKey = "bowl",
            ingredients = listOf(
                "Паста фузилли — 160 г",
                "Филе слабосолёного или свежего лосося — 220 г",
                "Бобы эдамаме — 100 г",
                "Авокадо — 1 шт",
                "Микрозелень и зелёный лук — 20 г",
                "Кунжут и соус спайси — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Отварите пасту аль денте в подсоленной воде.", timerMinutes = 9),
                RecipeStep(2, "Бланшируйте бобы эдамаме в кипятке и охладите.", timerMinutes = 3),
                RecipeStep(3, "Нарежьте лосось и авокадо кубиками, смешайте с остывшей пастой."),
                RecipeStep(4, "Полейте соусом, посыпьте кунжутом и микрозеленью.")
            )
        ),
        RecipeItem(
            id = "pasta_pesto_basil",
            title = "Паста с домашним соусом песто",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.ITALY,
            description = "Итальянская классика со свежим зелёным базиликом, кедровыми орешками и выдержанным пармезаном.",
            cookMinutes = 18,
            servings = 2,
            difficulty = "Легко",
            calories = 480,
            imageKey = "table",
            ingredients = listOf(
                "Спагетти — 200 г",
                "Базилик свежий — 50 г",
                "Пармезан — 60 г",
                "Орехи кедровые — 30 г",
                "Оливковое масло — 70 мл",
                "Чеснок — 1 зубчик"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте в блендере базилик, кедровые орехи, чеснок, сыр и оливковое масло."),
                RecipeStep(2, "Отварите спагетти до состояния аль денте, сохранив 50 мл воды от варки.", timerMinutes = 9),
                RecipeStep(3, "Смешайте горячую пасту с песто и водой от варки вне огня до кремового соуса.")
            )
        ),
        RecipeItem(
            id = "teriyaki_chicken_rice",
            title = "Курица терияки с жасминовым рисом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.JAPAN,
            description = "Сочные кусочки куриного бедра в глянцевой карамельной глазури с зелёным луком и кунжутом.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 490,
            imageKey = "bowl",
            ingredients = listOf(
                "Филе куриного бедра — 500 г",
                "Рис жасмин — 200 г",
                "Соевый соус — 60 мл",
                "Мёд — 2 ст. л.",
                "Чеснок и имбирь — по 10 г",
                "Кунжут и зелёный лук — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Промойте рис и поставьте вариться под крышкой на слабом огне.", timerMinutes = 15),
                RecipeStep(2, "Обжарьте кусочки курицы на сильном огне до золотистой корочки.", timerMinutes = 6),
                RecipeStep(3, "Влейте соевый соус, мёд, чеснок и имбирь, уваривайте до густой глазури.", timerMinutes = 4),
                RecipeStep(4, "Выложите курицу на рис и посыпьте кунжутом.")
            )
        ),
        RecipeItem(
            id = "baked_trout_herbs",
            title = "Запечённая форель с лимоном и травами",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.FRANCE,
            description = "Нежное филе форели, запечённое в духовке с розмарином, тимьяном и дольками лимона.",
            cookMinutes = 25,
            servings = 2,
            difficulty = "Легко",
            calories = 410,
            imageKey = "table",
            ingredients = listOf(
                "Филе форели — 400 г",
                "Лимон — 1 шт",
                "Розмарин и тимьян — 3 веточки",
                "Оливковое масло — 2 ст. л.",
                "Чеснок — 2 зубчика",
                "Морская соль и перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Разогрейте духовку до 190°C и выложите филе на пергамент."),
                RecipeStep(2, "Сбрызните рыбу маслом, соком лимона, добавьте травы и чеснок."),
                RecipeStep(3, "Запекайте до мягкости и лёгкого румянца.", timerMinutes = 16)
            )
        ),

        // САЛАТЫ
        RecipeItem(
            id = "greek_feta_salad",
            title = "Средиземноморский греческий салат",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.GREECE,
            description = "Хрустящие огурцы, сладкие томаты, оливки каламата и сливочная фета с орегано.",
            cookMinutes = 12,
            servings = 2,
            difficulty = "Легко",
            calories = 260,
            imageKey = "table",
            ingredients = listOf(
                "Томаты спелые — 250 г",
                "Огурцы — 200 г",
                "Перец сладкий — 1 шт",
                "Сыр фета — 150 г",
                "Оливки без косточки — 60 г",
                "Оливковое масло и орегано — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Крупно нарежьте томаты, огурцы и сладкий перец."),
                RecipeStep(2, "Добавьте оливки и кубики или целый ломтик феты."),
                RecipeStep(3, "Полейте оливковым маслом, лимонным соком и посыпьте орегано.")
            )
        ),
        RecipeItem(
            id = "quinoa_avocado_salad",
            title = "Зелёный салат с киноа и авокадо",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.MEXICO,
            description = "Суперфуд-салат с тёплой киноа, молодым шпинатом, лаймовой заправкой и тыквенными семечками.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 350,
            imageKey = "bowl",
            ingredients = listOf(
                "Киноа — 100 г",
                "Шпинат свежий — 80 г",
                "Авокадо — 1 шт",
                "Огурец — 1 шт",
                "Лайм — 1 шт",
                "Оливковое масло — 2 ст. л.",
                "Семечки тыквы — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Промойте киноа и отварите в подсоленной воде до раскрытия зёрен.", timerMinutes = 14),
                RecipeStep(2, "Смешайте шпинат, нарезанный огурец и ломтики авокадо."),
                RecipeStep(3, "Заправьте тёплую киноа и зелень смесью сока лайма и масла, украсьте семечками.")
            )
        ),
        RecipeItem(
            id = "caesar_grilled_chicken",
            title = "Цезарь с курицей-гриль",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.USA,
            description = "Хрустящие листья романо, сочная грудка-гриль, домашние гренки и нежная заправка с пармезаном.",
            cookMinutes = 22,
            servings = 2,
            difficulty = "Средне",
            calories = 430,
            imageKey = "bowl",
            ingredients = listOf(
                "Салат романо — 180 г",
                "Куриная грудка — 250 г",
                "Томаты черри — 100 г",
                "Пармезан — 40 г",
                "Хлеб для сухариков — 80 г",
                "Греческий йогурт, горчица, лимон — для соуса"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте куриную грудку на сковороде-гриль до готовности.", timerMinutes = 8),
                RecipeStep(2, "Подсушите кубики хлеба с чесночным маслом до хруста.", timerMinutes = 5),
                RecipeStep(3, "Смешайте соус из йогурта, горчицы, лимонного сока и пармезана."),
                RecipeStep(4, "Соедините листья романо, соус, нарезанную курицу, черри и гренки.")
            )
        ),

        // ДЕСЕРТЫ И ВЫПЕЧКА
        RecipeItem(
            id = "berry_charlotte_pie",
            title = "Воздушная шарлотка с яблоками",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Классический домашний пирог с нежным бисквитом, сочными яблоками и щепоткой корицы.",
            cookMinutes = 45,
            servings = 6,
            difficulty = "Легко",
            calories = 320,
            imageKey = "table",
            ingredients = listOf(
                "Яблоки кисло-сладкие — 4 шт",
                "Яйца куриные — 4 шт",
                "Сахар — 160 г",
                "Мука пшеничная — 160 г",
                "Корица — 1 ч. л.",
                "Сливочное масло — для формы"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с сахаром миксером до пышной светлой пены.", timerMinutes = 5),
                RecipeStep(2, "Аккуратно вмешайте просеянную муку, сохраняя воздушность теста."),
                RecipeStep(3, "Выложите нарезанные яблоки с корицей в форму и залейте тестом."),
                RecipeStep(4, "Выпекайте в разогретой до 180°C духовке до сухой шпажки.", timerMinutes = 35)
            )
        ),
        RecipeItem(
            id = "chia_mango_parfait",
            title = "Чиа-пудинг с манго и кокосом",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.THAILAND,
            description = "Лёгкий освежающий десерт без выпечки с нежным кокосовым кремом и пюре спелого манго.",
            cookMinutes = 15,
            servings = 2,
            difficulty = "Легко",
            calories = 270,
            imageKey = "bowl",
            ingredients = listOf(
                "Семена чиа — 4 ст. л.",
                "Кокосовое молоко — 250 мл",
                "Спелое манго — 1 шт",
                "Мёд или сироп агавы — 1 ст. л.",
                "Мята — для украшения"
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте кокосовое молоко, семена чиа и мёд в банке или креманке."),
                RecipeStep(2, "Охладите в холодильнике до загустения.", timerMinutes = 20),
                RecipeStep(3, "Пюрируйте мякоть манго и выложите слоем поверх пудинга, украсьте мятой.")
            )
        ),
        RecipeItem(
            id = "chocolate_fondant_cake",
            title = "Шоколадный фондан с жидкой серединкой",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.FRANCE,
            description = "Изысканный тёплый кекс из тёмного шоколада с тающей шоколадной начинкой внутри.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Средне",
            calories = 460,
            imageKey = "table",
            ingredients = listOf(
                "Тёмный шоколад 70% — 100 г",
                "Сливочное масло — 80 г",
                "Яйца куриные — 2 шт",
                "Сахар — 50 г",
                "Мука пшеничная — 40 г"
            ),
            steps = listOf(
                RecipeStep(1, "Растопите шоколад со сливочным маслом на водяной бане."),
                RecipeStep(2, "Взбейте яйца с сахаром, соедините с шоколадом и просеянной мукой."),
                RecipeStep(3, "Разлейте по смазанным формочкам и выпекайте при 200°C.", timerMinutes = 9)
            )
        ),

        // НАПИТКИ
        RecipeItem(
            id = "matcha_mint_lemonade",
            title = "Матча-тоник с лаймом и мятой",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.JAPAN,
            description = "Бодрящий изумрудный напиток с церемониальным чаем матча, лаймом и кристальным льдом.",
            cookMinutes = 5,
            servings = 1,
            difficulty = "Легко",
            calories = 75,
            imageKey = "landscape",
            ingredients = listOf(
                "Чай матча — 2 г",
                "Вода горячая (80°C) — 50 мл",
                "Тоник или газированная вода — 180 мл",
                "Лайм — 0.5 шт",
                "Свежая мята и лёд — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте матчу с горячей водой венчиком до однородной пенки."),
                RecipeStep(2, "Наполните высокий бокал льдом, добавьте дольки лайма, мяту и тоник."),
                RecipeStep(3, "Медленно влейте матчу сверху для красивого градиента.")
            )
        ),
        RecipeItem(
            id = "emerald_detox_smoothie",
            title = "Изумрудный смузи с киви и шпинатом",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.THAILAND,
            description = "Витаминный зелёный коктейль со шпинатом, спелым киви, зелёным яблоком и кокосовой водой.",
            cookMinutes = 5,
            servings = 2,
            difficulty = "Легко",
            calories = 140,
            imageKey = "landscape",
            ingredients = listOf(
                "Свежий шпинат — 40 г",
                "Киви — 2 шт",
                "Зелёное яблоко — 1 шт",
                "Кокосовая вода — 250 мл",
                "Лимонный сок — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Очистите киви и яблоко от кожуры, нарежьте крупными кусочками."),
                RecipeStep(2, "Сложите все ингредиенты в блендер и взбивайте до шёлковой текстуры.", timerMinutes = 1),
                RecipeStep(3, "Разлейте по охлаждённым стаканам и подавайте сразу.")
            )
        )
    )

    val bundledRecipes: List<RecipeItem> = (
        coreRecipes +
            OfflineRecipeWorldCatalog.extraRecipes +
            OfflineRecipeRollsAndDesserts.recipes +
            OfflineRecipeSoupsAndSalads.recipes +
            OfflineRecipeMainsCatalog.recipes +
            OfflineRecipeBreakfastAndDrinks.recipes +
            OfflineRecipeHomestyleCatalog.allRecipes
        ).distinctBy { it.id }
}
