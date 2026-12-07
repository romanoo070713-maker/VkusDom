package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeRollsAndDesserts {
    val recipes: List<RecipeItem> = listOf(
        // СЛАДКИЕ РУЛЕТЫ (SWEET ROLLS)
        RecipeItem(
            id = "lemon_meringue_roll_france",
            title = "Лимонный рулет с меренгой и курдом",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.FRANCE,
            description = "Невесомый рулет из запечённой меренги с шелковистым лимонным курдом и миндальными лепестками.",
            cookMinutes = 40,
            servings = 6,
            difficulty = "Средне",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Белки яичные — 5 шт",
                "Сахар мелкий — 220 г",
                "Лимонный курд — 180 г",
                "Сливки 33% — 150 мл",
                "Миндальные лепестки — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте белки с сахаром до плотных глянцевых пиков."),
                RecipeStep(2, "Выложите на пергамент, посыпьте миндалём и выпекайте при 160°C.", timerMinutes = 22),
                RecipeStep(3, "Остудите корж, нанесите взбитые сливки и лимонный курд, аккуратно сверните рулет.")
            )
        ),
        RecipeItem(
            id = "pistachio_raspberry_roll_italy",
            title = "Фисташковый рулет с малиновым конфи",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.ITALY,
            description = "Ароматный бисквитный рулет на сицилийской фисташковой пасте с сыром рикотта и ягодами.",
            cookMinutes = 35,
            servings = 6,
            difficulty = "Средне",
            calories = 335,
            imageKey = "table",
            ingredients = listOf(
                "Яйца — 4 шт",
                "Фисташковая паста — 50 г",
                "Мука пшеничная — 85 г",
                "Рикотта — 250 г",
                "Малиновое конфи — 120 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с сахаром и фисташковой пастой, добавьте муку."),
                RecipeStep(2, "Выпекайте корж на противне при 185°C.", timerMinutes = 11),
                RecipeStep(3, "Промажьте взбитой рикоттой, добавьте малиновое конфи и сверните плотный рулет.")
            )
        ),
        RecipeItem(
            id = "cardamom_kardemummabullar_sweden",
            title = "Шведские витые рулеты с кардамоном",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.SWEDEN,
            description = "Классические скандинавские сдобные узелки-рулеты со свежемолотым зелёным кардамоном и ванилью.",
            cookMinutes = 65,
            servings = 10,
            difficulty = "Средне",
            calories = 325,
            imageKey = "table",
            ingredients = listOf(
                "Мука — 500 г",
                "Молоко — 250 мл",
                "Сливочное масло — 110 г",
                "Зелёный кардамон молотый — 2 ч. л.",
                "Сахар — 100 г",
                "Дрожжи сухие — 7 г"
            ),
            steps = listOf(
                RecipeStep(1, "Замесите эластичное тесто и дайте ему подняться в тепле.", timerMinutes = 35),
                RecipeStep(2, "Раскатайте пласт, смажьте маслом с кардамоном и сахаром, нарежьте полосками и скрутите узелки."),
                RecipeStep(3, "Выпекайте при 200°C до золотистой корочки.", timerMinutes = 13)
            )
        ),
        RecipeItem(
            id = "pumpkin_spice_roll_usa",
            title = "Пряный тыквенный рулет с крем-чизом",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.USA,
            description = "Влажный осенний бисквит с пюре запечённой тыквы, мускатным орехом и сливочным кремом.",
            cookMinutes = 40,
            servings = 8,
            difficulty = "Легко",
            calories = 305,
            imageKey = "table",
            ingredients = listOf(
                "Пюре тыквы — 160 г",
                "Яйца — 3 шт",
                "Мука — 95 г",
                "Сыр креметте — 220 г",
                "Корица, имбирь и мускатный орех — 1.5 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с сахаром и тыквенным пюре, вмешайте муку со специями."),
                RecipeStep(2, "Выпекайте корж при 185°C, затем сверните тёплым с полотенцем.", timerMinutes = 14),
                RecipeStep(3, "Намажьте сливочный крем, сверните обратно и охладите.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "caramel_banana_roll_thailand",
            title = "Кокосово-банановый рулет с карамелью",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.THAILAND,
            description = "Тропический мягкий бисквит с карамелизованным бананом, лаймовой цедрой и кокосовым кремом.",
            cookMinutes = 35,
            servings = 6,
            difficulty = "Легко",
            calories = 290,
            imageKey = "bowl",
            ingredients = listOf(
                "Бананы спелые — 2 шт",
                "Кокосовые сливки — 200 мл",
                "Яйца — 4 шт",
                "Мука — 90 г",
                "Тростниковый сахар — 70 г"
            ),
            steps = listOf(
                RecipeStep(1, "Карамелизуйте ломтики банана с тростниковым сахаром на сковороде.", timerMinutes = 5),
                RecipeStep(2, "Испеките ванильный бисквитный корж при 180°C.", timerMinutes = 12),
                RecipeStep(3, "Промажьте взбитыми кокосовыми сливками, выложите бананы и сверните рулет.")
            )
        ),
        RecipeItem(
            id = "chocolate_cherry_roll_austria",
            title = "Шоколадный рулет «Шварцвальд» с вишней",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.AUSTRIA,
            description = "Насыщенный какао-бисквит с лёгкими взбитыми сливками, пряной вишней и шоколадной стружкой.",
            cookMinutes = 40,
            servings = 8,
            difficulty = "Средне",
            calories = 345,
            imageKey = "table",
            ingredients = listOf(
                "Яйца — 4 шт",
                "Какао-порошок — 30 г",
                "Мука — 65 г",
                "Вишня без косточки — 200 г",
                "Сливки 33% — 250 мл",
                "Тёмный шоколад — 50 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с сахаром, добавьте просеянную муку и какао, испеките корж.", timerMinutes = 12),
                RecipeStep(2, "Проварите вишню с ложкой сахара и кукурузным крахмалом до густоты.", timerMinutes = 5),
                RecipeStep(3, "Покройте корж сливками и вишнёвой начинкой, сверните и украсьте шоколадом.")
            )
        ),
        RecipeItem(
            id = "condensed_milk_roll_russia",
            title = "Бисквитный рулет с варёной сгущёнкой",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.RUSSIA,
            description = "Любимый классический рулет детства с нежным сметанным кремом, варёной сгущёнкой и грецким орехом.",
            cookMinutes = 30,
            servings = 6,
            difficulty = "Легко",
            calories = 370,
            imageKey = "table",
            ingredients = listOf(
                "Яйца — 4 шт",
                "Мука и сахар — по 120 г",
                "Варёная сгущёнка — 180 г",
                "Масло сливочное — 70 г",
                "Грецкие орехи — 50 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с сахаром в пышную массу и вмешайте муку."),
                RecipeStep(2, "Выпекайте тонкий бисквит при 190°C до лёгкой золотистости.", timerMinutes = 10),
                RecipeStep(3, "Взбейте масло со сгущёнкой, промажьте корж, посыпьте орехами и сверните рулет.")
            )
        ),
        RecipeItem(
            id = "chestnut_montblanc_roll_france",
            title = "Каштановый рулет «Монблан» с ванилью",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.FRANCE,
            description = "Изысканный парижский десертный рулет с кремом из сладких каштанов и взбитым шантильи.",
            cookMinutes = 40,
            servings = 6,
            difficulty = "Сложно",
            calories = 355,
            imageKey = "table",
            ingredients = listOf(
                "Каштановое пюре сладкое — 200 г",
                "Сливки 33% — 220 мл",
                "Яйца — 4 шт",
                "Мука миндальная — 60 г",
                "Ванильный сахар — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Испеките нежный миндально-ванильный бисквит при 180°C.", timerMinutes = 12),
                RecipeStep(2, "Взбейте сливки с ванилью, соедините часть с каштановым пюре."),
                RecipeStep(3, "Сверните рулет с кремом и украсьте тонкими нитями каштанового крема.")
            )
        ),

        // СЛАДКОЕ И ДЕСЕРТЫ (DESSERTS)
        RecipeItem(
            id = "panna_cotta_berry_italy",
            title = "Сливочная панна-котта с ягодным соусом",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.ITALY,
            description = "Шелковистый североитальянский десерт из ванильных сливок под ярким соусом из клубники и базилика.",
            cookMinutes = 20,
            servings = 4,
            difficulty = "Легко",
            calories = 285,
            imageKey = "bowl",
            ingredients = listOf(
                "Сливки 33% — 400 мл",
                "Молоко — 100 мл",
                "Сахар — 60 г",
                "Желатин листовой — 8 г",
                "Клубника свежая — 200 г"
            ),
            steps = listOf(
                RecipeStep(1, "Прогрейте сливки с молоком, сахаром и ванилью, растворите набухший желатин.", timerMinutes = 6),
                RecipeStep(2, "Разлейте по креманкам и охладите до полного застывания.", timerMinutes = 40),
                RecipeStep(3, "Подавайте с пюре свежей клубники.")
            )
        ),
        RecipeItem(
            id = "cannoli_ricotta_italy",
            title = "Сицилийские канноли с кремом рикотта",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.ITALY,
            description = "Хрустящие золотистые трубочки с нежнейшей начинкой из рикотты, апельсиновых цукатов и фисташек.",
            cookMinutes = 45,
            servings = 8,
            difficulty = "Средне",
            calories = 330,
            imageKey = "table",
            ingredients = listOf(
                "Рикотта — 350 г",
                "Сахарная пудра — 80 г",
                "Мука — 200 г",
                "Шоколадные капли и фисташки — по 40 г",
                "Цедра апельсина — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Замесите крутое тесто для трубочек, тонко раскатайте и обжарьте на металлических формах.", timerMinutes = 12),
                RecipeStep(2, "Протрите рикотту с сахарной пудрой, цедрой и шоколадной крошкой."),
                RecipeStep(3, "Начините остывшие трубочки перед самой подачей и украсьте фисташками.")
            )
        ),
        RecipeItem(
            id = "sachertorte_austria",
            title = "Венский шоколадный торт «Захер»",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.AUSTRIA,
            description = "Легендарный австрийский шоколадный бисквит с прослойкой абрикосового конфитюра и глянцевой глазурью.",
            cookMinutes = 65,
            servings = 8,
            difficulty = "Сложно",
            calories = 420,
            imageKey = "table",
            ingredients = listOf(
                "Тёмный шоколад — 200 г",
                "Сливочное масло — 140 г",
                "Яйца — 5 шт",
                "Абрикосовый джем — 180 г",
                "Мука пшеничная — 130 г"
            ),
            steps = listOf(
                RecipeStep(1, "Растопите шоколад с маслом, вмешайте желтки, муку и взбитые белки."),
                RecipeStep(2, "Выпекайте корж в форме при 170°C.", timerMinutes = 40),
                RecipeStep(3, "Разрежьте, промажьте тёплым абрикосовым джемом и залейте шоколадной глазурью.")
            )
        ),
        RecipeItem(
            id = "mochi_strawberry_japan",
            title = "Японские пирожные дайфуку моти с клубникой",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.JAPAN,
            description = "Нежное тягучее рисовое тесто моти с кремовой начинкой и целой сочной клубникой внутри.",
            cookMinutes = 25,
            servings = 6,
            difficulty = "Средне",
            calories = 210,
            imageKey = "bowl",
            ingredients = listOf(
                "Клейкая рисовая мука — 130 г",
                "Вода или молоко — 180 мл",
                "Клубника — 6 шт",
                "Творожный сыр или паста анко — 150 г",
                "Кукурузный крахмал — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте рисовую муку с сахаром и водой, заварите тесто на пару или в микроволновке.", timerMinutes = 4),
                RecipeStep(2, "Оберните ягоды клубники кремом, затем расплющите тёплые лепёшки моти."),
                RecipeStep(3, "Спрячьте ягоду с кремом внутрь теста и обваляйте в крахмале.")
            )
        ),
        RecipeItem(
            id = "medovik_cake_russia",
            title = "Классический русский медовик со сметаной",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Тончайшие ароматные медовые коржи, пропитанные нежным сметанно-сливочным кремом.",
            cookMinutes = 70,
            servings = 10,
            difficulty = "Средне",
            calories = 385,
            imageKey = "table",
            ingredients = listOf(
                "Мёд натуральный — 100 г",
                "Сливочное масло — 100 г",
                "Мука — 400 г",
                "Сметана 25% — 550 г",
                "Яйца — 2 шт",
                "Сахар — 160 г"
            ),
            steps = listOf(
                RecipeStep(1, "Прогрейте мёд с маслом и содой на водяной бане до янтарной пены.", timerMinutes = 6),
                RecipeStep(2, "Замесите тесто, раскатайте 8 тонких коржей и выпеките по 4 минуты каждый.", timerMinutes = 25),
                RecipeStep(3, "Взбейте сметану с сахарной пудрой, прослоите коржи и посыпьте крошкой.")
            )
        ),
        RecipeItem(
            id = "new_york_cheesecake_usa",
            title = "Чизкейк «Нью-Йорк» с ванилью",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.USA,
            description = "Плотный, шелковистый сливочный чизкейк на хрустящей песочной основе с ягодным топпингом.",
            cookMinutes = 75,
            servings = 8,
            difficulty = "Средне",
            calories = 410,
            imageKey = "table",
            ingredients = listOf(
                "Сливочный сыр — 600 г",
                "Сливки 33% — 180 мл",
                "Печенье песочное — 200 г",
                "Сливочное масло — 80 г",
                "Яйца — 3 шт",
                "Сахар — 150 г"
            ),
            steps = listOf(
                RecipeStep(1, "Утрамбуйте крошку печенья с маслом в форму и запеките основу.", timerMinutes = 10),
                RecipeStep(2, "Смешайте сыр, сливки, сахар и яйца без лишнего взбивания."),
                RecipeStep(3, "Выпекайте на водяной бане при 150°C до лёгкого дрожания центра.", timerMinutes = 55)
            )
        ),
        RecipeItem(
            id = "churros_chocolate_mexico",
            title = "Мексиканские чуррос с горячим шоколадом",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.MEXICO,
            description = "Хрустящие ребристые палочки из заварного теста в коричном сахаре с густым пряным шоколадным соусом.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 375,
            imageKey = "table",
            ingredients = listOf(
                "Вода — 250 мл",
                "Мука — 160 г",
                "Сливочное масло — 50 г",
                "Тёмный шоколад и сливки — по 100 г",
                "Сахар с корицей — 60 г"
            ),
            steps = listOf(
                RecipeStep(1, "Доведите воду с маслом до кипения, заварите муку и остудите."),
                RecipeStep(2, "Отсадите полоски через насадку-звёздочку и обжарьте до золотистого хруста.", timerMinutes = 8),
                RecipeStep(3, "Обваляйте в коричном сахаре и подайте с растопленным шоколадом со сливками.")
            )
        ),
        RecipeItem(
            id = "baklava_honey_greece",
            title = "Греческая пахлава с фисташками и мёдом",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.GREECE,
            description = "Десятки хрустящих слоёв теста фило с дроблёными фисташками, грецким орехом и лимонно-медовым сиропом.",
            cookMinutes = 60,
            servings = 12,
            difficulty = "Средне",
            calories = 390,
            imageKey = "table",
            ingredients = listOf(
                "Тесто фило — 400 г",
                "Грецкие орехи и фисташки — 300 г",
                "Сливочное масло — 180 г",
                "Мёд — 150 г",
                "Лимонный сок и корица — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Выложите слои теста фило, промазывая каждый маслом и пересыпая орехами."),
                RecipeStep(2, "Нарежьте ромбами и выпекайте при 175°C до золотистого цвета.", timerMinutes = 40),
                RecipeStep(3, "Полейте горячую пахлаву холодным медово-лимонным сиропом и дайте пропитаться.")
            )
        )
    )
}
