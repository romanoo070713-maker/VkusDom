package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeHomestyleMoreB {
    val recipes: List<RecipeItem> = listOf(
        RecipeItem(
            id = "pork_goulash_gravy_home",
            title = "Домашний гуляш из свинины с подливкой",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Мягкие кусочки тушёной свинины в густой томатной подливке — идеально к картофельному пюре, гречке или макаронам.",
            cookMinutes = 45,
            servings = 4,
            difficulty = "Легко",
            calories = 410,
            imageKey = "bowl",
            ingredients = listOf(
                "Свинина (лопатка или шея) — 550 г",
                "Лук репчатый — 1 шт",
                "Томатная паста — 2 ст. л.",
                "Мука пшеничная — 1.5 ст. л.",
                "Вода горячая — 300 мл",
                "Лавровый лист, соль, перец, масло"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте свинину небольшими кубиками и обжарьте с луком до румяности.", timerMinutes = 8),
                RecipeStep(2, "Посыпьте мясо мукой, перемешайте и обжаривайте ещё 1 минуту."),
                RecipeStep(3, "Добавьте томатную пасту, влейте воду, посолите, добавьте лавровый лист и тушите под крышкой.", timerMinutes = 32)
            )
        ),
        RecipeItem(
            id = "chicken_legs_rice_skillet",
            title = "Куриные голени с рисом в одной посуде",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Ленивый домашний ужин: румяные голени запекаются или тушатся прямо поверх рассыпчатого риса с овощами.",
            cookMinutes = 40,
            servings = 4,
            difficulty = "Легко",
            calories = 430,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриные голени — 6 шт",
                "Рис — 250 г",
                "Морковь и лук — по 1 шт",
                "Чеснок — 2 зубчика",
                "Вода или бульон — 500 мл",
                "Соль, паприка, куркума"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите голени солью и паприкой, быстро обжарьте до корочки.", timerMinutes = 7),
                RecipeStep(2, "Обжарьте лук с морковью, всыпьте промытый рис и залейте горячей водой."),
                RecipeStep(3, "Выложите голени сверху, накройте крышкой и томите на слабом огне до готовности.", timerMinutes = 25)
            )
        ),
        RecipeItem(
            id = "braised_cabbage_sausages_home",
            title = "Тушёная капуста с сосисками и томатом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматная, мягкая и сытная тушёная капуста с поджаренными сосисками на каждый день.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 310,
            imageKey = "bowl",
            ingredients = listOf(
                "Капуста белокочанная — 600 г",
                "Сосиски — 4-5 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Томатная паста — 2 ст. л.",
                "Масло растительное, соль, лавровый лист"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте нарезанный лук и тёртую морковь, затем добавьте кружочки сосисок.", timerMinutes = 5),
                RecipeStep(2, "Выложите нашинкованную капусту, посолите и тушите под крышкой, помешивая.", timerMinutes = 18),
                RecipeStep(3, "Добавьте томатную пасту, 50 мл воды и лавровый лист, потушите ещё 7 минут.", timerMinutes = 7)
            )
        ),
        RecipeItem(
            id = "stuffed_peppers_minced_home",
            title = "Фаршированные перцы в сметанном соусе",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Сочные сладкие перцы, начинённые фаршем и рисом, тушёные в нежной томатно-сметанной подливе.",
            cookMinutes = 50,
            servings = 5,
            difficulty = "Средне",
            calories = 360,
            imageKey = "bowl",
            ingredients = listOf(
                "Сладкий перец — 6-7 шт",
                "Фарш мясной — 500 г",
                "Рис промытый — 100 г",
                "Лук и морковь — по 1 шт",
                "Сметана — 3 ст. л.",
                "Томатная паста — 2 ст. л.",
                "Вода — 350 мл"
            ),
            steps = listOf(
                RecipeStep(1, "Очистите перцы от семян. Смешайте фарш с сырым или полуготовым рисом, луком, солью и перцем."),
                RecipeStep(2, "Наполните перцы начинкой и плотно поставьте их в кастрюлю или глубокую сковороду."),
                RecipeStep(3, "Залейте соусом из сметаны, томатной пасты и воды, тушите под крышкой.", timerMinutes = 40)
            )
        ),
        RecipeItem(
            id = "fish_carrot_onion_marinade_home",
            title = "Рыба под маринадом из моркови и лука",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Домашняя классика из нежного белого филе минтая или трески под сладковатым томатно-овощным соусом.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 260,
            imageKey = "bowl",
            ingredients = listOf(
                "Филе минтая или трески — 600 г",
                "Морковь — 2 крупных",
                "Лук репчатый — 2 шт",
                "Томатная паста — 2 ст. л.",
                "Мука — 2 ст. л.",
                "Соль, сахар, лавровый лист"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте рыбу кусками, посолите, обваляйте в муке и обжарьте с обеих сторон.", timerMinutes = 8),
                RecipeStep(2, "На другой сковороде потушите лук и тёртую морковь с томатной пастой и 100 мл воды.", timerMinutes = 10),
                RecipeStep(3, "Выложите овощной маринад на рыбу и протомите всё вместе под крышкой.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "omelette_roll_cheese_ham",
            title = "Яичный рулет с сыром и зеленью",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Красивый и очень простой завтрак за 7 минут: тонкий яичный блинчик с расплавленным сыром, свёрнутый рулетом.",
            cookMinutes = 8,
            servings = 2,
            difficulty = "Легко",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 3 шт",
                "Молоко — 2 ст. л.",
                "Сыр твёрдый — 60 г",
                "Укроп — 10 г",
                "Масло сливочное — 10 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с молоком и щепоткой соли."),
                RecipeStep(2, "Вылейте смесь на разогретую сковороду как тонкий блин, посыпьте сыром и укропом."),
                RecipeStep(3, "Когда сыр начнёт плавиться, аккуратно сверните рулет лопаткой прямо на сковороде.", timerMinutes = 4)
            )
        ),
        RecipeItem(
            id = "peas_puree_fried_onion_home",
            title = "Гороховое пюре с жареным луком",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Сытный бархатистый домашний гарнир из жёлтого гороха с золотистым жареным лучком и сливочным маслом.",
            cookMinutes = 50,
            servings = 4,
            difficulty = "Легко",
            calories = 270,
            imageKey = "bowl",
            ingredients = listOf(
                "Горох колотый — 300 г",
                "Вода — 750 мл",
                "Лук репчатый — 2 шт",
                "Масло сливочное — 30 г",
                "Масло растительное — 2 ст. л.",
                "Соль — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Промойте горох, залейте водой и варите на тихом огне, периодически помешивая, до разваривания.", timerMinutes = 45),
                RecipeStep(2, "В конце посолите, добавьте сливочное масло и взбейте толкушкой или блендером в нежное пюре."),
                RecipeStep(3, "Подавайте с хрустящим золотистым жареным луком.")
            )
        ),
        RecipeItem(
            id = "pasta_egg_pan_home",
            title = "Жареные макароны с яйцом и сыром",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Быстрый домашний способ превратить отварные макароны в румяное сытное блюдо на сковороде за 7 минут.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 390,
            imageKey = "bowl",
            ingredients = listOf(
                "Макароны отварные — 300 г",
                "Яйца куриные — 2 шт",
                "Сыр твёрдый — 50 г",
                "Масло сливочное — 20 г",
                "Соль, перец и зелень"
            ),
            steps = listOf(
                RecipeStep(1, "Разогрейте сливочное масло на сковороде и слегка подрумяньте макароны.", timerMinutes = 4),
                RecipeStep(2, "Вбейте прямо к макаронам яйца и быстро перемешивайте до их схватывания.", timerMinutes = 2),
                RecipeStep(3, "Посыпьте тёртым сыром и зеленью и снимите с огня.")
            )
        ),
        RecipeItem(
            id = "potato_zrazy_mushroom_home",
            title = "Картофельные зразы с грибами и луком",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Румяные домашние картофельные котлетки с ароматной грибной начинкой внутри.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Средне",
            calories = 320,
            imageKey = "table",
            ingredients = listOf(
                "Картофель — 700 г",
                "Шампиньоны — 250 г",
                "Лук репчатый — 1 шт",
                "Яйцо — 1 шт",
                "Мука — 3 ст. л.",
                "Соль, перец, масло для жарки"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите картофель, разомните в сухое пюре, остудите и вмешайте яйцо с мукой.", timerMinutes = 18),
                RecipeStep(2, "Обжарьте мелко нарезанные грибы с луком до испарения влаги.", timerMinutes = 7),
                RecipeStep(3, "Сформируйте лепёшки, положите грибы в центр, защипните края и обжарьте с обеих сторон.", timerMinutes = 8)
            )
        ),
        RecipeItem(
            id = "baked_apples_honey_cottage",
            title = "Запечённые яблоки с творогом и мёдом",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Лёгкий и полезный тёплый домашний десерт с нежной творожно-медовой начинкой и корицей.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 180,
            imageKey = "table",
            ingredients = listOf(
                "Яблоки крупные — 4 шт",
                "Творог — 150 г",
                "Мёд — 2 ст. л.",
                "Изюм или орехи — 30 г",
                "Корица — 0.5 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Вырежьте сердцевину у яблок, оставив донышко целым."),
                RecipeStep(2, "Смешайте творог, мёд, изюм и корицу и наполните яблоки."),
                RecipeStep(3, "Запекайте в духовке при 180°C до мягкости яблок.", timerMinutes = 20)
            )
        ),
        RecipeItem(
            id = "sweet_cocoa_sausage_home",
            title = "Шоколадная колбаса из печенья и сгущёнки",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.RUSSIA,
            description = "Классический сладкий рулет без выпечки из песочного печенья, какао, сливочного масла и грецких орехов.",
            cookMinutes = 15,
            servings = 6,
            difficulty = "Легко",
            calories = 410,
            imageKey = "table",
            ingredients = listOf(
                "Печенье песочное — 350 г",
                "Сгущённое молоко — 200 г",
                "Масло сливочное — 120 г",
                "Какао-порошок — 3 ст. л.",
                "Грецкие орехи — 60 г"
            ),
            steps = listOf(
                RecipeStep(1, "Поломайте печенье руками на мелкие кусочки и порубите орехи."),
                RecipeStep(2, "Растопите масло с какао и сгущёнкой, слегка остудите и перемешайте с печеньем и орехами."),
                RecipeStep(3, "Сформируйте плотную колбаску в плёнке и уберите в холодильник до застывания.", timerMinutes = 60)
            )
        ),
        RecipeItem(
            id = "pancake_roll_condensed_milk",
            title = "Сладкие блинчики с творогом и сгущёнкой",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.RUSSIA,
            description = "Тонкие домашние блины на молоке, свёрнутые сладкими рулетиками со сливочно-творожным кремом.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 340,
            imageKey = "table",
            ingredients = listOf(
                "Молоко — 400 мл",
                "Яйца — 2 шт",
                "Мука — 150 г",
                "Творог — 250 г",
                "Сгущёнка — 3 ст. л.",
                "Сахар, соль, масло"
            ),
            steps = listOf(
                RecipeStep(1, "Замесите жидкое блинное тесто из молока, яиц, муки, сахара и масла, испеките тонкие блины.", timerMinutes = 15),
                RecipeStep(2, "Разомните творог со сгущёнкой до кремообразной начинки."),
                RecipeStep(3, "Смажьте блины начинкой и сверните аккуратными рулетиками.")
            )
        ),
        RecipeItem(
            id = "mannik_kefir_cake_home",
            title = "Пышный домашний манник на кефире",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Нежный рассыпчатый пирог к чаю из манки и кефира, который всегда получается высоким и мягким.",
            cookMinutes = 45,
            servings = 6,
            difficulty = "Легко",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Манная крупа — 200 г",
                "Кефир — 250 мл",
                "Сахар — 160 г",
                "Яйца — 2 шт",
                "Масло сливочное растопленное — 80 г",
                "Сода или разрыхлитель — 1 ч. л.",
                "Мука — 80 г"
            ),
            steps = listOf(
                RecipeStep(1, "Залейте манку кефиром и оставьте набухнуть на 15 минут.", timerMinutes = 15),
                RecipeStep(2, "Добавьте яйца, сахар, масло, муку и разрыхлитель, перемешайте."),
                RecipeStep(3, "Выпекайте в смазанной форме при 180°C до сухой шпажки.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "dried_fruit_compote_home",
            title = "Домашний компот из сухофруктов",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматный витаминный узвар из сушёных яблок, груш и кураги с мягкой природной сладостью.",
            cookMinutes = 25,
            servings = 6,
            difficulty = "Легко",
            calories = 95,
            imageKey = "landscape",
            ingredients = listOf(
                "Смесь сухофруктов (яблоки, груши, курага, чернослив) — 250 г",
                "Вода — 2 л",
                "Сахар или мёд — 2-3 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Хорошо промойте сухофрукты в тёплой воде."),
                RecipeStep(2, "Залейте водой, доведите до кипения и варите на минимальном огне под крышкой.", timerMinutes = 20),
                RecipeStep(3, "Добавьте сахар по вкусу, выключите плиту и дайте настояться.")
            )
        ),
        RecipeItem(
            id = "mint_lemon_tea_home",
            title = "Домашний чай с лимоном, мятой и мёдом",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.RUSSIA,
            description = "Быстрый согревающий напиток в заварочном чайнике для уютного вечера дома.",
            cookMinutes = 7,
            servings = 3,
            difficulty = "Легко",
            calories = 45,
            imageKey = "landscape",
            ingredients = listOf(
                "Чёрный или зелёный листовой чай — 2 ч. л.",
                "Кипяток — 600 мл",
                "Лимон — 3 дольки",
                "Свежая мята — 2 веточки",
                "Мёд — 2 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Положите в чайник заварку, мяту и дольки лимона."),
                RecipeStep(2, "Залейте горячей водой и дайте настояться.", timerMinutes = 5),
                RecipeStep(3, "Разлейте по кружкам и добавьте ложку мёда.")
            )
        )
    )
}
