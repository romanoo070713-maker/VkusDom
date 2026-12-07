package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeBreakfastAndDrinks {
    val recipes: List<RecipeItem> = listOf(
        // ЗАВТРАКИ (BREAKFASTS)
        RecipeItem(
            id = "almond_croissant_france",
            title = "Хрустящие миндальные круассаны с франжипаном",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.FRANCE,
            description = "Слоёные тёплые круассаны с ароматным запечённым миндальным кремом и сахарной пудрой.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 390,
            imageKey = "table",
            ingredients = listOf(
                "Круассаны готовые или тесто — 4 шт",
                "Миндальная мука — 100 г",
                "Сливочное масло — 70 г",
                "Сахарная пудра и яйцо — 70 г / 1 шт",
                "Миндальные лепестки — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте мягкое масло с сахарной пудрой, яйцом и миндальной мукой в крем франжипан."),
                RecipeStep(2, "Разрежьте круассаны, промажьте кремом внутри и сверху, посыпьте лепестками."),
                RecipeStep(3, "Запеките при 185°C до румяной хрустящей корочки.", timerMinutes = 14)
            )
        ),
        RecipeItem(
            id = "french_omelette_herbs",
            title = "Нежный французский омлет с зеленью и бри",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.FRANCE,
            description = "Шелковистый сливочный омлет без корочки, тающий во рту с сыром бри и шнитт-луком.",
            cookMinutes = 10,
            servings = 1,
            difficulty = "Легко",
            calories = 330,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 3 шт",
                "Сливочное масло — 20 г",
                "Сыр бри — 40 г",
                "Шнитт-лук и петрушка — 10 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца вилкой до однородности без пены."),
                RecipeStep(2, "Растопите масло на среднем огне, влейте яйца и непрерывно помешивайте до нежного крема.", timerMinutes = 3),
                RecipeStep(3, "Выложите ломтики сыра бри, сверните рулетом и посыпьте зеленью.")
            )
        ),
        RecipeItem(
            id = "blini_cottage_cheese_russia",
            title = "Тонкие кружевные блинчики с творогом",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Ажурные золотистые блинчики на молоке с ванильной творожной начинкой и ягодами.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 340,
            imageKey = "table",
            ingredients = listOf(
                "Молоко — 500 мл",
                "Яйца — 2 шт",
                "Мука — 180 г",
                "Творог с изюмом и ванилью — 300 г",
                "Сливочное масло — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца, молоко, сахар и муку в жидкое однородное тесто без комочков."),
                RecipeStep(2, "Выпеките тонкие румяные блины с двух сторон.", timerMinutes = 15),
                RecipeStep(3, "Заверните сладкий творог конвертиками и слегка подрумяньте на сливочном масле.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "eggs_benedict_usa",
            title = "Яйца Бенедикт с соусом голландез",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.USA,
            description = "Поджаренная булочка бриошь, слабосолёный лосось, яйцо пашот и тёплый лимонно-сливочный соус.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Средне",
            calories = 450,
            imageKey = "table",
            ingredients = listOf(
                "Булочки бриошь — 2 шт",
                "Яйца — 4 шт",
                "Слабосолёный лосось — 120 г",
                "Сливочное масло — 90 г",
                "Лимонный сок — 1 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте 2 желтка с лимонным соком на водяной бане, постепенно вливая растопленное масло.", timerMinutes = 6),
                RecipeStep(2, "Отварите 2 яйца пашот в слегка кипящей воде.", timerMinutes = 3),
                RecipeStep(3, "Выложите на подсушенные половинки бриоши лосось, яйцо пашот и полейте голландезом.")
            )
        ),
        RecipeItem(
            id = "huevos_rancheros_mexico",
            title = "Завтрак Уэвос Ранчерос с фасолью и сальсой",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.MEXICO,
            description = "Яичница на хрустящей кукурузной тортилье с пряной чёрной фасолью, сальсой и авокадо.",
            cookMinutes = 18,
            servings = 2,
            difficulty = "Легко",
            calories = 410,
            imageKey = "bowl",
            ingredients = listOf(
                "Тортильи — 2 шт",
                "Яйца — 2 шт",
                "Чёрная фасоль — 120 г",
                "Томаты черри и авокадо — 150 г",
                "Кинза и лайм — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Прогрейте фасоль с томатной сальсой на сковороде.", timerMinutes = 5),
                RecipeStep(2, "Подрумяньте тортильи и пожарьте глазунью.", timerMinutes = 4),
                RecipeStep(3, "Выложите фасоль и яйца на лепёшки, добавьте ломтики авокадо и кинзу.")
            )
        ),
        RecipeItem(
            id = "shakshuka_georgian_spices",
            title = "Шакшука с перцем, томатами и кинзой",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.GEORGIA,
            description = "Пряные томлёные томаты со сладким перцем, запечённые с яйцами, раскрошенной брынзой и зеленью.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 320,
            imageKey = "bowl",
            ingredients = listOf(
                "Томаты спелые — 400 г",
                "Перец сладкий — 1 шт",
                "Яйца — 4 шт",
                "Брынза или фета — 60 г",
                "Кинза, чеснок и хмели-сунели — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте нарезанный перец, лук и чеснок с пряностями.", timerMinutes = 6),
                RecipeStep(2, "Добавьте протёртые томаты и потушите до загустения соуса.", timerMinutes = 7),
                RecipeStep(3, "Сделайте углубления, вбейте яйца и накройте крышкой до схватывания белка.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "swedish_pancakes_lingonberry",
            title = "Шведские тонкие блинчики с брусникой",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.SWEDEN,
            description = "Нежнейшие сливочные блинчики с ванилью, подающиеся со взбитыми сливками и кисло-сладкой брусникой.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 350,
            imageKey = "table",
            ingredients = listOf(
                "Яйца — 3 шт",
                "Молоко — 450 мл",
                "Мука — 160 г",
                "Сливочное масло растопленное — 40 г",
                "Брусничный джем и сливки — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте яйца, муку, молоко, масло и щепотку соли до шёлкового теста."),
                RecipeStep(2, "Выпекайте тонкие золотистые блинчики на сковороде.", timerMinutes = 14),
                RecipeStep(3, "Сложите треугольниками и подавайте с ягодами брусники.")
            )
        ),
        RecipeItem(
            id = "tamago_sando_japan",
            title = "Японский нежный сэндвич Тамаго Сандо",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.JAPAN,
            description = "Культовый токийский сэндвич с воздушным кремовым яичным салатом на мягком молочном хлебе.",
            cookMinutes = 15,
            servings = 2,
            difficulty = "Легко",
            calories = 360,
            imageKey = "table",
            ingredients = listOf(
                "Молочный хлеб без корочек — 4 ломтика",
                "Яйца — 4 шт",
                "Майонез японский или сливочный — 3 ст. л.",
                "Сливки или молоко — 1 ст. л.",
                "Щепотка белого перца и сахара"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите яйца вкрутую и охладите в ледяной воде.", timerMinutes = 9),
                RecipeStep(2, "Разомните яйца вилкой со сливками, майонезом и белым перцем в нежную массу."),
                RecipeStep(3, "Намажьте толстым слоем между ломтиками хлеба и разрежьте пополам.")
            )
        ),

        // НАПИТКИ (DRINKS)
        RecipeItem(
            id = "vietnamese_iced_coffee",
            title = "Вьетнамский ледяной кофе со сгущёнкой",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.VIETNAM,
            description = "Крепкий ароматный кофе тёмной обжарки со сладким сгущённым молоком и кристальным льдом.",
            cookMinutes = 7,
            servings = 1,
            difficulty = "Легко",
            calories = 145,
            imageKey = "landscape",
            ingredients = listOf(
                "Молотый кофе крепкой обжарки — 18 г",
                "Вода горячая — 110 мл",
                "Сгущённое молоко — 2 ст. л.",
                "Лёд — 1 полный стакан"
            ),
            steps = listOf(
                RecipeStep(1, "Налейте на дно бокала сгущённое молоко."),
                RecipeStep(2, "Заварите крепкий кофе через фин или френч-пресс и влейте сверху.", timerMinutes = 4),
                RecipeStep(3, "Хорошо перемешайте и добавьте кубики льда.")
            )
        ),
        RecipeItem(
            id = "espresso_tonic_citrus_italy",
            title = "Итальянский цитрусовый эспрессо-тоник",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.ITALY,
            description = "Освежающий двухслойный кофейный напиток с тоником, долькой апельсина и розмарином.",
            cookMinutes = 5,
            servings = 1,
            difficulty = "Легко",
            calories = 65,
            imageKey = "landscape",
            ingredients = listOf(
                "Свежий двойной эспрессо — 60 мл",
                "Охлаждённый тоник — 160 мл",
                "Долька апельсина и веточка розмарина — 1 шт",
                "Лёд — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Наполните бокал льдом, положите дольку апельсина и налейте тоник."),
                RecipeStep(2, "Аккуратно влейте остывший эспрессо по ложке, сохранив градиент."),
                RecipeStep(3, "Украсьте веточкой розмарина и сразу подавайте.")
            )
        ),
        RecipeItem(
            id = "thai_mango_lassi",
            title = "Шёлковый манговый ласси с кардамоном",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.THAILAND,
            description = "Густой бархатный напиток из спелого жёлтого манго, греческого йогурта, мёда и щепотки кардамона.",
            cookMinutes = 5,
            servings = 2,
            difficulty = "Легко",
            calories = 175,
            imageKey = "landscape",
            ingredients = listOf(
                "Спелое манго — 1 большое",
                "Натуральный йогурт — 200 мл",
                "Молоко — 80 мл",
                "Мёд и кардамон — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте мякоть спелого манго и сложите в блендер."),
                RecipeStep(2, "Добавьте йогурт, молоко, мёд, лёд и кардамон, взбивайте до крема.", timerMinutes = 1),
                RecipeStep(3, "Разлейте по бокалам и украсьте мятой.")
            )
        ),
        RecipeItem(
            id = "horchata_cinnamon_mexico",
            title = "Мексиканская орчата с корицей и ванилью",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.MEXICO,
            description = "Прохладный освежающий рисовый напиток с миндалём, корицей, ванилью и ноткой сгущённого молока.",
            cookMinutes = 15,
            servings = 4,
            difficulty = "Легко",
            calories = 150,
            imageKey = "landscape",
            ingredients = listOf(
                "Рис белый длиннозёрный — 150 г",
                "Миндаль очищенный — 40 г",
                "Вода — 1 л",
                "Палочка корицы и ваниль — по 1 шт / 1 ч. л.",
                "Сахар или сгущённое молоко — 3 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Замочите рис с миндалём и корицей в воде.", timerMinutes = 15),
                RecipeStep(2, "Взбейте всё в блендере до белого молока и процедите через мелкое сито."),
                RecipeStep(3, "Подсластите ванилью со сгущёнкой и подавайте со льдом.")
            )
        ),
        RecipeItem(
            id = "sbiten_spiced_honey_russia",
            title = "Пряный медовый сбитень с имбирём и клюквой",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.RUSSIA,
            description = "Старинный согревающий напиток на гречишном мёде с клюквой, корицей, гвоздикой и цедрой апельсина.",
            cookMinutes = 15,
            servings = 3,
            difficulty = "Легко",
            calories = 110,
            imageKey = "landscape",
            ingredients = listOf(
                "Вода — 700 мл",
                "Клюква — 100 г",
                "Мёд гречишный — 3 ст. л.",
                "Имбирь, корица, гвоздика и бадьян — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Доведите воду со специями, цедрой и размятой клюквой до кипения.", timerMinutes = 8),
                RecipeStep(2, "Снимите с огня, дайте слегка остыть до 70°C и растворите мёд."),
                RecipeStep(3, "Процедите через ситечко и подавайте горячим.")
            )
        ),
        RecipeItem(
            id = "lavender_berry_lemonade_france",
            title = "Прованский лавандовый лимонад с черникой",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.FRANCE,
            description = "Утончённый игристый лимонад с деликатным ароматом сушёной лаванды, черничным пюре и лимоном.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 85,
            imageKey = "landscape",
            ingredients = listOf(
                "Черника свежая или замороженная — 80 г",
                "Пищевые цветки лаванды — 0.5 ч. л.",
                "Лимонный сок — 50 мл",
                "Сахар или мёд — 2 ст. л.",
                "Газированная вода — 400 мл"
            ),
            steps = listOf(
                RecipeStep(1, "Заварите лаванду в 100 мл кипятка с сахаром, процедите и остудите.", timerMinutes = 5),
                RecipeStep(2, "Разомните чернику с лимонным соком на дне кувшина."),
                RecipeStep(3, "Влейте лавандовый сироп, газированную воду и добавьте лёд.")
            )
        )
    )
}
