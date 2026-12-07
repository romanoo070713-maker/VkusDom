package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeHomestyleMoreA {
    val recipes: List<RecipeItem> = listOf(
        RecipeItem(
            id = "millet_porridge_pumpkin_home",
            title = "Пшённая каша на молоке с тыквой",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Тёплая солнечная домашняя каша со сладкой тыквой и сливочным маслом.",
            cookMinutes = 30,
            servings = 3,
            difficulty = "Легко",
            calories = 260,
            imageKey = "bowl",
            ingredients = listOf(
                "Пшено — 150 г",
                "Тыква очищенная — 250 г",
                "Молоко — 500 мл",
                "Вода — 150 мл",
                "Сахар — 1.5 ст. л.",
                "Масло сливочное — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Тщательно промойте пшено в горячей воде, чтобы убрать горечь, и нарежьте тыкву мелкими кубиками."),
                RecipeStep(2, "Залейте тыкву с пшеном водой и варите 10 минут до впитывания жидкости.", timerMinutes = 10),
                RecipeStep(3, "Влейте молоко, добавьте сахар и щепотку соли, томите на тихом огне до мягкости.", timerMinutes = 18),
                RecipeStep(4, "Положите сливочное масло и дайте каше настояться под крышкой.")
            )
        ),
        RecipeItem(
            id = "wheat_porridge_butter_home",
            title = "Пшеничная каша на молоке",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Сытная и мягкая домашняя каша из пшеничной крупы с маслом — отличный вариант для спокойного утра.",
            cookMinutes = 22,
            servings = 3,
            difficulty = "Легко",
            calories = 250,
            imageKey = "bowl",
            ingredients = listOf(
                "Пшеничная крупа — 150 г",
                "Вода — 200 мл",
                "Молоко — 450 мл",
                "Сахар — 1 ст. л.",
                "Соль — 0.5 ч. л.",
                "Масло сливочное — 25 г"
            ),
            steps = listOf(
                RecipeStep(1, "Промойте крупу, залейте водой и доведите до кипения."),
                RecipeStep(2, "Когда вода впитается, влейте молоко, добавьте соль и сахар."),
                RecipeStep(3, "Варите на минимальном огне, периодически помешивая, затем заправьте маслом.", timerMinutes = 15)
            )
        ),
        RecipeItem(
            id = "egg_in_bread_window_home",
            title = "Яичница в окошке из хлеба",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Хрустящий поджаренный кусочек хлеба с запечённым внутри нежным яйцом — готовится за 5 минут.",
            cookMinutes = 7,
            servings = 2,
            difficulty = "Легко",
            calories = 290,
            imageKey = "table",
            ingredients = listOf(
                "Тостовый хлеб или батон — 2 ломтика",
                "Яйца куриные — 2 шт",
                "Масло сливочное — 15 г",
                "Соль, перец, укроп — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Вырежьте стаканом или ножом серединку в каждом ломтике хлеба."),
                RecipeStep(2, "Поджарьте хлеб с одной стороны на сливочном масле, переверните и вбейте в отверстие яйцо."),
                RecipeStep(3, "Посолите и жарьте на слабом огне до схватывания белка.", timerMinutes = 4)
            )
        ),
        RecipeItem(
            id = "curd_cheese_pancakes_raisins",
            title = "Творожники с изюмом на сковороде",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Мягкие домашние творожные лепёшки со сладким изюмом, идеальные со сметаной или ягодным джемом.",
            cookMinutes = 20,
            servings = 3,
            difficulty = "Легко",
            calories = 330,
            imageKey = "table",
            ingredients = listOf(
                "Творог — 400 г",
                "Яйцо — 1 шт",
                "Изюм — 50 г",
                "Сахар — 2 ст. л.",
                "Мука пшеничная — 4 ст. л.",
                "Масло растительное — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Залейте изюм тёплой водой на 5 минут и обсушите.", timerMinutes = 5),
                RecipeStep(2, "Смешайте творог, яйцо, сахар, муку и изюм."),
                RecipeStep(3, "Сформируйте творожники и обжарьте на среднем огне до румяности с двух сторон.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "potato_cheese_flatbread_home",
            title = "Картофельные лепёшки с сыром на сковороде",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Простые сытные лепёшки из вчерашнего картофельного пюре или отварного картофеля с тянущимся сыром.",
            cookMinutes = 20,
            servings = 3,
            difficulty = "Легко",
            calories = 350,
            imageKey = "table",
            ingredients = listOf(
                "Картофель отварной или пюре — 400 г",
                "Сыр твёрдый — 100 г",
                "Мука пшеничная — 120 г",
                "Яйцо — 1 шт",
                "Зелень, соль и сливочное масло — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Разомните картофель с яйцом, солью и мукой в мягкое тесто."),
                RecipeStep(2, "Смешайте тёртый сыр с зеленью, заверните начинку в лепёшки и аккуратно раскатайте."),
                RecipeStep(3, "Жарьте на сухой или слегка смазанной маслом сковороде с обеих сторон.", timerMinutes = 8)
            )
        ),
        RecipeItem(
            id = "lazy_vareniki_cottage_home",
            title = "Ленивые вареники из творога со сметаной",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Любимый быстрый завтрак детства: мягкие творожные подушечки, варятся всего 3 минуты.",
            cookMinutes = 15,
            servings = 3,
            difficulty = "Легко",
            calories = 310,
            imageKey = "bowl",
            ingredients = listOf(
                "Творог 5-9% — 350 г",
                "Яйцо — 1 шт",
                "Мука пшеничная — 4 ст. л.",
                "Сахар — 1.5 ст. л.",
                "Масло сливочное — 20 г",
                "Сметана — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Разомните творог с яйцом, сахаром, щепоткой соли и мукой."),
                RecipeStep(2, "Скатайте тонкую колбаску на присыпанной мукой доске и нарежьте небольшими кусочками."),
                RecipeStep(3, "Опустите в кипящую подсоленную воду и варите после всплытия 2-3 минуты.", timerMinutes = 3),
                RecipeStep(4, "Выложите на тарелку, заправьте сливочным маслом и подавайте со сметаной.")
            )
        ),
        RecipeItem(
            id = "egg_cheese_spread_home",
            title = "Домашняя намазка из яиц и плавленого сыра",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Нежный бутербродный паштет за 10 минут — идеально на свежий хлеб, батон или тосты.",
            cookMinutes = 12,
            servings = 4,
            difficulty = "Легко",
            calories = 230,
            imageKey = "table",
            ingredients = listOf(
                "Яйца варёные — 4 шт",
                "Сырок плавленый — 2 шт",
                "Чеснок — 1 зубчик",
                "Укроп — 15 г",
                "Майонез или густая сметана — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Отварите яйца вкрутую и остудите в холодной воде.", timerMinutes = 9),
                RecipeStep(2, "Натрите яйца и слегка подмороженные плавленые сырки на мелкой тёрке."),
                RecipeStep(3, "Добавьте измельчённый чеснок, укроп и сметану, тщательно перемешайте.")
            )
        ),
        RecipeItem(
            id = "mushroom_potato_soup_home",
            title = "Простой грибной суп с шампиньонами",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматный лёгкий домашний суп на каждый день с обжаренными шампиньонами, картофелем и укропом.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 180,
            imageKey = "soup",
            ingredients = listOf(
                "Шампиньоны — 300 г",
                "Картофель — 4 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Масло сливочное и растительное — по 1 ст. л.",
                "Соль, перец, лавровый лист, укроп"
            ),
            steps = listOf(
                RecipeStep(1, "Поставьте кастрюлю с 2 литрами воды, добавьте нарезанный картофель и варите.", timerMinutes = 15),
                RecipeStep(2, "На сковороде обжарьте лук, морковь и нарезанные шампиньоны до румяности.", timerMinutes = 8),
                RecipeStep(3, "Переложите зажарку в суп, добавьте специи и проварите ещё 5 минут.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "sorrel_green_borscht_home",
            title = "Зелёный борщ со щавелем и яйцом",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Освежающий весенне-летний домашний суп с приятной кислинкой свежего щавеля, картофелем и варёным яйцом.",
            cookMinutes = 35,
            servings = 5,
            difficulty = "Легко",
            calories = 210,
            imageKey = "soup",
            ingredients = listOf(
                "Куриный бульон или вода — 2 л",
                "Щавель свежий — 150 г",
                "Картофель — 4 шт",
                "Яйца варёные — 3 шт",
                "Морковь и лук — по 1 шт",
                "Сметана и укроп — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите картофель в бульоне вместе с пассерованными луком и морковью.", timerMinutes = 15),
                RecipeStep(2, "Добавьте крупно нарезанный щавель и варите всего 3-4 минуты.", timerMinutes = 4),
                RecipeStep(3, "Разлейте суп по тарелкам, добавьте половинки варёных яиц и ложку сметаны.")
            )
        ),
        RecipeItem(
            id = "cheese_crouton_soup_home",
            title = "Сырный суп с плавленым сырком и картошкой",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Нежный сливочный суп из самых простых домашних продуктов, который готовится за 25 минут.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 280,
            imageKey = "soup",
            ingredients = listOf(
                "Куриное филе — 250 г",
                "Плавленый сыр для супа — 180 г",
                "Картофель — 3 шт",
                "Морковь и лук — по 1 шт",
                "Сухарики из батона — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите нарезанную кусочками курицу и картофель в 1.5 л воды.", timerMinutes = 15),
                RecipeStep(2, "Добавьте пассерованные морковь с луком и натёртый плавленый сыр, помешивайте до полного растворения.", timerMinutes = 6),
                RecipeStep(3, "Подавайте с зеленью и тёплыми сухариками.")
            )
        ),
        RecipeItem(
            id = "beetroot_cold_svekolnik_home",
            title = "Холодный свекольник со сметаной и яйцом",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Освежающий рубиновый летний суп с отварной свёклой, хрустящими огурчиками, зеленью и сметаной.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 160,
            imageKey = "soup",
            ingredients = listOf(
                "Свёкла варёная — 2 шт",
                "Огурцы свежие — 2 шт",
                "Яйца варёные — 3 шт",
                "Укроп и зелёный лук — 1 пучок",
                "Вода охлаждённая — 1 л",
                "Лимонный сок — 1 ст. л.",
                "Сметана и соль — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите варёную свёклу на крупной тёрке и залейте холодной кипячёной водой с лимонным соком и солью."),
                RecipeStep(2, "Нарежьте свежие огурцы и варёные яйца кубиками, мелко порубите зелень."),
                RecipeStep(3, "Соедините всё, охладите 10 минут и подавайте с ложкой сметаны.")
            )
        ),
        RecipeItem(
            id = "herring_under_fur_coat_home",
            title = "Сельдь под шубой по-домашнему",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Классический слоёный домашний салат с сочной сельдью, отварными овощами и нежной сеточкой майонеза.",
            cookMinutes = 45,
            servings = 6,
            difficulty = "Средне",
            calories = 290,
            imageKey = "bowl",
            ingredients = listOf(
                "Филе слабосолёной сельди — 250 г",
                "Свёкла варёная — 2 шт",
                "Картофель варёный — 3 шт",
                "Морковь варёная — 2 шт",
                "Яйца варёные — 2 шт",
                "Лук репчатый — 0.5 шт",
                "Майонез — 150 г"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите отварные овощи и яйца на крупной тёрке, а сельдь и лук нарежьте мелкими кубиками."),
                RecipeStep(2, "Выложите слоями: картофель, сельдь с луком, морковь, яйца и свёкла, промазывая слои майонезом."),
                RecipeStep(3, "Дайте салату настояться в холодильнике для пропитки.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "beet_garlic_walnut_salad",
            title = "Свекольный салат с чесноком и сметаной",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Простой и полезный домашний салат из сладкой отварной свёклы, пикантного чеснока и грецких орехов.",
            cookMinutes = 10,
            servings = 3,
            difficulty = "Легко",
            calories = 170,
            imageKey = "bowl",
            ingredients = listOf(
                "Свёкла варёная — 2 шт",
                "Чеснок — 2 зубчика",
                "Грецкие орехи — 30 г",
                "Сметана или майонез — 2 ст. л.",
                "Соль — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите готовую остывшую свёклу на крупной тёрке."),
                RecipeStep(2, "Добавьте пропущенный через пресс чеснок и рубленые грецкие орехи."),
                RecipeStep(3, "Посолите, заправьте сметаной и перемешайте.")
            )
        ),
        RecipeItem(
            id = "radish_cucumber_egg_salad",
            title = "Весенний салат с редисом, яйцом и луком",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Хрустящий весенний салат за 7 минут из свежего редиса, огурца, зелёного лука и сметаны.",
            cookMinutes = 12,
            servings = 3,
            difficulty = "Легко",
            calories = 135,
            imageKey = "bowl",
            ingredients = listOf(
                "Редис — 200 г",
                "Огурец свежий — 1 шт",
                "Яйца варёные — 3 шт",
                "Лук зелёный и укроп — 30 г",
                "Сметана — 2.5 ст. л.",
                "Соль — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите яйца вкрутую и остудите.", timerMinutes = 9),
                RecipeStep(2, "Нарежьте редис и огурец тонкими кружочками, яйца — дольками."),
                RecipeStep(3, "Добавьте зелень, соль, сметану и аккуратно перемешайте.")
            )
        ),
        RecipeItem(
            id = "carrot_garlic_cheese_salad",
            title = "Морковный салат с сыром и чесноком",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Яркий пикантный салат за 5 минут из свежей хрустящей морковки, тёртого сыра и чеснока.",
            cookMinutes = 7,
            servings = 2,
            difficulty = "Легко",
            calories = 210,
            imageKey = "bowl",
            ingredients = listOf(
                "Морковь свежая — 2 шт",
                "Сыр твёрдый — 80 г",
                "Чеснок — 1-2 зубчика",
                "Майонез или сметана — 2 ст. л.",
                "Соль — щепотка"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите очищенную морковь на мелкой или средней тёрке."),
                RecipeStep(2, "Добавьте тёртый сыр и давленый чеснок."),
                RecipeStep(3, "Заправьте сметаной или майонезом, посолите и сразу подавайте.")
            )
        )
    )
}
