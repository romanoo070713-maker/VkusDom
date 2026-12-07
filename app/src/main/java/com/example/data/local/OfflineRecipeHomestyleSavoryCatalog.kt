package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeHomestyleSavoryCatalog {
    val recipes: List<RecipeItem> = listOf(
        RecipeItem(
            id = "chicken_cutlets_pan_home",
            title = "Румяные куриные котлеты на сковороде",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Сочные домашние куриные котлеты с размоченным в молоке батоном, мягкие и нежные внутри.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 310,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриный фарш — 500 г",
                "Батон — 2 ломтика",
                "Молоко — 80 мл",
                "Лук репчатый — 1 шт",
                "Яйцо — 1 шт",
                "Соль, перец и панировочные сухари — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Замочите батон в молоке, затем разомните и смешайте с фаршем, тёртым луком, яйцом, солью и перцем."),
                RecipeStep(2, "Сформируйте влажными руками овальные котлеты и обваляйте в сухарях."),
                RecipeStep(3, "Обжарьте на среднем огне по 4 минуты с каждой стороны, затем доведите под крышкой.", timerMinutes = 12)
            )
        ),
        RecipeItem(
            id = "baked_chicken_potatoes_home",
            title = "Курица с картошкой в духовке",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Беспроигрышный домашний ужин на одном противне: румяные куриные ножки и пропитанная соками картошечка.",
            cookMinutes = 50,
            servings = 4,
            difficulty = "Легко",
            calories = 420,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриные бёдра или голени — 700 г",
                "Картофель — 800 г",
                "Майонез или сметана — 2 ст. л.",
                "Чеснок — 3 зубчика",
                "Паприка, соль, чёрный перец — по вкусу",
                "Масло растительное — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте курицу со сметаной, давленым чесноком, солью и паприкой."),
                RecipeStep(2, "Нарежьте картофель крупными дольками, посолите, сбрызните маслом и выложите в форму вместе с курицей."),
                RecipeStep(3, "Запекайте при 190°C до золотистой корочки на курице и мягкости картофеля.", timerMinutes = 40)
            )
        ),
        RecipeItem(
            id = "lazy_cabbage_rolls_home",
            title = "Ленивые голубцы в соусе",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Все вкусы домашних голубцов без лишней возни с заворачиванием листьев — тушатся в нежном сметанно-томатном соусе.",
            cookMinutes = 40,
            servings = 4,
            difficulty = "Легко",
            calories = 350,
            imageKey = "bowl",
            ingredients = listOf(
                "Фарш мясной — 450 г",
                "Капуста белокочанная — 300 г",
                "Рис отварной до полуготовности — 100 г",
                "Лук и морковь — по 1 шт",
                "Сметана — 3 ст. л.",
                "Томатная паста — 2 ст. л.",
                "Вода — 200 мл"
            ),
            steps = listOf(
                RecipeStep(1, "Мелко нашинкуйте капусту, смешайте с фаршем, полуготовым рисом, солью и перцем."),
                RecipeStep(2, "Сформируйте крупные котлетки и слегка обжарьте их на сковороде.", timerMinutes = 6),
                RecipeStep(3, "Залейте смесью сметаны, томатной пасты и воды, накройте крышкой и тушите на тихом огне.", timerMinutes = 25)
            )
        ),
        RecipeItem(
            id = "liver_sour_cream_home",
            title = "Куриная печень в сметане с луком",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Очень мягкая и нежная печень в сливочной подливке, которая идеально сочетается с гречкой или картофельным пюре.",
            cookMinutes = 20,
            servings = 3,
            difficulty = "Легко",
            calories = 280,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриная печень — 500 г",
                "Лук репчатый — 2 шт",
                "Сметана — 150 г",
                "Мука — 1 ст. л.",
                "Масло растительное — 2 ст. л.",
                "Соль и чёрный перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте полукольца лука до мягкости и лёгкой золотистости.", timerMinutes = 5),
                RecipeStep(2, "Добавьте очищенную и нарезанную печень, обжарьте на среднем огне, помешивая.", timerMinutes = 5),
                RecipeStep(3, "Присыпьте мукой, добавьте сметану и 50 мл воды, посолите и тушите под крышкой.", timerMinutes = 7)
            )
        ),
        RecipeItem(
            id = "sausages_pasta_cheese_home",
            title = "Макароны с сосисками и сыром",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Максимально простой студенческий и семейный ужин за 12 минут: горячие макароны с поджаренными сосисками и плавленым сыром.",
            cookMinutes = 14,
            servings = 2,
            difficulty = "Легко",
            calories = 460,
            imageKey = "bowl",
            ingredients = listOf(
                "Макароны — 200 г",
                "Сосиски молочные — 4 шт",
                "Сыр твёрдый — 60 г",
                "Масло сливочное — 20 г",
                "Соль и кетчуп — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите макароны в подсоленной воде до готовности и откиньте на дуршлаг.", timerMinutes = 9),
                RecipeStep(2, "Нарежьте сосиски кружочками и быстро подрумяньте на сливочном масле.", timerMinutes = 3),
                RecipeStep(3, "Смешайте горячие макароны с сосисками и сразу посыпьте тёртым сыром.")
            )
        ),
        RecipeItem(
            id = "boiled_new_potatoes_dill_home",
            title = "Отварной картофель с маслом и укропом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматный молодой или обычный картофель, покрытый тающим сливочным маслом, свежим укропом и щепоткой чеснока.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 220,
            imageKey = "bowl",
            ingredients = listOf(
                "Картофель — 800 г",
                "Масло сливочное — 45 г",
                "Свежий укроп — 1 пучок",
                "Чеснок — 1 зубчик",
                "Соль — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Очистите картофель, залейте водой, посолите и варите после закипания до мягкости.", timerMinutes = 18),
                RecipeStep(2, "Слейте воду и слегка подсушите клубни на тёплой плите."),
                RecipeStep(3, "Добавьте сливочное масло, рубленый укроп и чеснок, накройте крышкой и встряхните кастрюлю.")
            )
        ),
        RecipeItem(
            id = "zucchini_pancakes_home",
            title = "Кабачковые оладьи со сметаной",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Лёгкие летние оладушки из натёртых кабачков с зеленью, которые прекрасно подходят для быстрого ужина.",
            cookMinutes = 20,
            servings = 3,
            difficulty = "Легко",
            calories = 210,
            imageKey = "table",
            ingredients = listOf(
                "Кабачок молодой — 500 г",
                "Яйцо — 1 шт",
                "Мука пшеничная — 4 ст. л.",
                "Укроп и чеснок — по вкусу",
                "Соль, перец и масло для жарки"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите кабачок на крупной тёрке, посолите, подождите 5 минут и хорошо отожмите сок.", timerMinutes = 5),
                RecipeStep(2, "Смешайте кабачок с яйцом, мукой, укропом и щепоткой перца."),
                RecipeStep(3, "Обжаривайте оладьи на среднем огне по 3 минуты с каждой стороны и подавайте со сметаной.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "rice_minced_meat_skillet_home",
            title = "Рис с фаршем и морковью на сковороде",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Домашнее сытное блюдо одной сковороды: рассыпчатый рис, пропитанный мясным соком, жареным луком и морковью.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 390,
            imageKey = "bowl",
            ingredients = listOf(
                "Рис длиннозёрный — 200 г",
                "Фарш мясной — 350 г",
                "Лук репчатый — 1 шт",
                "Морковь — 1 шт",
                "Вода горячая — 420 мл",
                "Соль, паприка, чёрный перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте лук с тёртой морковью, добавьте фарш и готовьте до изменения цвета.", timerMinutes = 8),
                RecipeStep(2, "Всыпьте промытый рис, добавьте специи и залейте горячей водой."),
                RecipeStep(3, "Накройте крышкой и томите на минимальном огне до полного впитывания воды.", timerMinutes = 18)
            )
        ),
        RecipeItem(
            id = "vinegret_classic_home",
            title = "Домашний винегрет с ароматным маслом",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Яркий овощной салат из варёной свёклы, картофеля, солёных огурчиков и зелёного горошка.",
            cookMinutes = 45,
            servings = 5,
            difficulty = "Легко",
            calories = 160,
            imageKey = "bowl",
            ingredients = listOf(
                "Свёкла — 2 шт",
                "Картофель — 3 шт",
                "Морковь — 1 шт",
                "Огурцы солёные — 3 шт",
                "Горошек зелёный консервированный — 150 г",
                "Лук репчатый и ароматное подсолнечное масло — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите или запеките свёклу, картофель и морковь в мундире, полностью остудите.", timerMinutes = 35),
                RecipeStep(2, "Нарежьте все овощи и солёные огурцы аккуратными мелкими кубиками."),
                RecipeStep(3, "Перемешайте свёклу с каплей масла отдельно, затем соедините с остальными ингредиентами и горошком.")
            )
        ),
        RecipeItem(
            id = "cabbage_carrot_salad_home",
            title = "Витаминный салат из капусты с морковью",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Хрустящий и свежий домашний салат за 5 минут, который идеально подходит к котлетам, пюре и гречке.",
            cookMinutes = 7,
            servings = 3,
            difficulty = "Легко",
            calories = 110,
            imageKey = "bowl",
            ingredients = listOf(
                "Капуста белокочанная — 300 г",
                "Морковь — 1 шт",
                "Масло растительное — 2 ст. л.",
                "Яблочный уксус или сок лимона — 1 ч. л.",
                "Сахар — 0.5 ч. л.",
                "Соль — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Тонко нашинкуйте капусту и слегка перетрите руками с солью и сахаром до появления сока."),
                RecipeStep(2, "Добавьте натёртую на крупной тёрке морковь."),
                RecipeStep(3, "Заправьте маслом с лимонным соком и перемешайте.")
            )
        ),
        RecipeItem(
            id = "crab_stick_corn_salad_home",
            title = "Крабовый салат с кукурузой и яйцом",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Знакомый домашний салат из крабовых палочек, сладкой кукурузы, свежих огурцов и варёных яиц.",
            cookMinutes = 15,
            servings = 4,
            difficulty = "Легко",
            calories = 220,
            imageKey = "bowl",
            ingredients = listOf(
                "Крабовые палочки — 200 г",
                "Кукуруза сладкая — 1 банка",
                "Яйца куриные — 3 шт",
                "Огурец свежий — 1 шт",
                "Майонез или сметана — 3 ст. л.",
                "Соль и зелёный лук — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите яйца вкрутую, остудите и нарежьте кубиками.", timerMinutes = 10),
                RecipeStep(2, "Нарежьте крабовые палочки и огурец, слейте жидкость с кукурузы."),
                RecipeStep(3, "Соедините всё в салатнике, добавьте зелёный лук, посолите и заправьте майонезом.")
            )
        ),
        RecipeItem(
            id = "waffle_cake_condensed_milk",
            title = "Вафельный торт со сгущёнкой за 10 минут",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Самый быстрый домашний десерт без выпечки: хрустящие вафельные коржи с кремом из варёной сгущёнки и масла.",
            cookMinutes = 12,
            servings = 6,
            difficulty = "Легко",
            calories = 380,
            imageKey = "table",
            ingredients = listOf(
                "Вафельные коржи готовые — 1 упаковка",
                "Варёная сгущёнка — 1 банка (370 г)",
                "Масло сливочное мягкое — 120 г",
                "Грецкие орехи или арахис — 50 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте мягкое сливочное масло с варёной сгущёнкой до однородного гладкого крема.", timerMinutes = 3),
                RecipeStep(2, "Промажьте каждый вафельный корж кремом, складывая их стопкой."),
                RecipeStep(3, "Посыпьте верх измельчёнными орехами и дайте пропитаться в холодильнике 30 минут.")
            )
        )
    )
}
