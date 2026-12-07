package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeHomestyleExtraCatalog {
    val recipes: List<RecipeItem> = listOf(
        RecipeItem(
            id = "rice_porridge_milk_home",
            title = "Молочная рисовая каша с маслом",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Нежная, разваристая и сладковатая рисовая каша на молоке со сливочным маслом — тёплый домашний завтрак.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 280,
            imageKey = "bowl",
            ingredients = listOf(
                "Круглозёрный рис — 150 г",
                "Вода — 200 мл",
                "Молоко — 500 мл",
                "Сахар — 2 ст. л.",
                "Соль — 0.5 ч. л.",
                "Масло сливочное — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Промойте рис, залейте водой и варите на тихом огне до почти полного впитывания воды.", timerMinutes = 8),
                RecipeStep(2, "Влейте тёплое молоко, добавьте соль и сахар, перемешайте."),
                RecipeStep(3, "Томите на минимальном огне, периодически помешивая, до кремовой густоты.", timerMinutes = 15),
                RecipeStep(4, "Добавьте кусочек сливочного масла и дайте постоять под крышкой.")
            )
        ),
        RecipeItem(
            id = "oatmeal_milk_butter_home",
            title = "Овсяная каша на молоке по-домашнему",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Классическая утренняя геркулесовая каша на молоке с маслом, сахаром и щепоткой соли за 10 минут.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 270,
            imageKey = "bowl",
            ingredients = listOf(
                "Овсяные хлопья — 100 г",
                "Молоко — 400 мл",
                "Вода — 100 мл",
                "Сахар — 1.5 ст. л.",
                "Соль — щепотка",
                "Масло сливочное — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте молоко с водой и доведите до кипения."),
                RecipeStep(2, "Всыпьте хлопья, посолите, добавьте сахар и варите на слабом огне, помешивая.", timerMinutes = 7),
                RecipeStep(3, "Снимите с плиты, положите сливочное масло и накройте крышкой на 2 минуты.", timerMinutes = 2)
            )
        ),
        RecipeItem(
            id = "scrambled_eggs_sausage_home",
            title = "Яичница с колбасой и зелёным луком",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Сытный и самый быстрый домашний завтрак: румяные кружочки варёной колбасы, яйца и свежий зелёный лук.",
            cookMinutes = 8,
            servings = 2,
            difficulty = "Легко",
            calories = 360,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 4 шт",
                "Варёная колбаса или сосиски — 150 г",
                "Зелёный лук — 2 перышка",
                "Масло растительное или сливочное — 1 ст. л.",
                "Соль и чёрный перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте колбасу кубиками или кружочками и обжарьте с обеих сторон до румяности.", timerMinutes = 3),
                RecipeStep(2, "Разбейте сверху яйца, посолите и поперчите."),
                RecipeStep(3, "Готовьте под крышкой или без до желаемой готовности желтка и посыпьте зелёным луком.", timerMinutes = 4)
            )
        ),
        RecipeItem(
            id = "garlic_cheese_croutons_home",
            title = "Гренки с сыром и чесноком",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Хрустящие поджаренные гренки с натёртым чесноком и шапочкой из расплавленного тёртого сыра.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 330,
            imageKey = "table",
            ingredients = listOf(
                "Батон или чёрный хлеб — 6 ломтиков",
                "Сыр твёрдый — 90 г",
                "Чеснок — 2 зубчика",
                "Майонез или сметана — 2 ст. л.",
                "Масло растительное — 1.5 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте ломтики хлеба на сковороде с одной стороны до хрустящей корочки.", timerMinutes = 3),
                RecipeStep(2, "Смешайте тёртый сыр с майонезом и измельчённым чесноком."),
                RecipeStep(3, "Переверните гренки, выложите сырную массу сверху и накройте крышкой на тихом огне, пока сыр не расплавится.", timerMinutes = 4)
            )
        ),
        RecipeItem(
            id = "lavash_cheese_roll_home",
            title = "Хрустящий лаваш с сыром и зеленью",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Быстрые горячие конвертики из тонкого лаваша с тянущимся сыром и укропом — готовы за 7 минут на сухой сковороде.",
            cookMinutes = 8,
            servings = 2,
            difficulty = "Легко",
            calories = 320,
            imageKey = "table",
            ingredients = listOf(
                "Лаваш тонкий — 1 лист",
                "Сыр сулугуни или твёрдый — 150 г",
                "Укроп и кинза — 20 г",
                "Масло сливочное — 10 г"
            ),
            steps = listOf(
                RecipeStep(1, "Натрите сыр на крупной тёрке и смешайте с мелко нарубленной зеленью."),
                RecipeStep(2, "Разрежьте лаваш на полосы, выложите начинку и сверните треугольниками или рулетиками."),
                RecipeStep(3, "Обжарьте с обеих сторон на разогретой сковороде со сливочным маслом до хруста.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "stuffed_eggs_cheese_garlic",
            title = "Яйца, фаршированные сыром и чесноком",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Классическая домашняя закуска из варёных яиц с нежной сырно-желтковой начинкой и зеленью.",
            cookMinutes = 15,
            servings = 3,
            difficulty = "Легко",
            calories = 240,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 5 шт",
                "Сыр твёрдый или плавленый — 70 г",
                "Чеснок — 1 зубчик",
                "Майонез или сметана — 2 ст. л.",
                "Укроп, соль, перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите яйца вкрутую, остудите в холодной воде и очистите.", timerMinutes = 10),
                RecipeStep(2, "Разрежьте вдоль пополам, достаньте желтки и разомните вилкой с тёртым сыром, чесноком и майонезом."),
                RecipeStep(3, "Наполните половинки белков начинкой и украсьте веточкой укропа.")
            )
        ),
        RecipeItem(
            id = "pea_soup_smoked_home",
            title = "Домашний гороховый суп с гренками",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Наваристый золотистый гороховый суп с мягким картофелем, морковкой, копчёностями и хрустящими сухариками.",
            cookMinutes = 55,
            servings = 6,
            difficulty = "Легко",
            calories = 310,
            imageKey = "soup",
            ingredients = listOf(
                "Горох колотый — 220 г",
                "Копчёные рёбрышки или колбаски — 300 г",
                "Картофель — 3 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Батон для сухариков — 3 ломтика",
                "Соль, лавровый лист, масло — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Промойте горох, залейте 2.2 л воды и варите вместе с копчёностями на тихом огне до мягкости.", timerMinutes = 35),
                RecipeStep(2, "Добавьте кубики картофеля и пассерованные лук с морковью, варите до готовности.", timerMinutes = 15),
                RecipeStep(3, "Подсушите кубики батона на сухой сковороде и подавайте суп с горстью сухариков.")
            )
        ),
        RecipeItem(
            id = "shchi_cabbage_home",
            title = "Щи из свежей капусты по-домашнему",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматные домашние щи с тонкой соломкой свежей капусты, картошкой и сметаной на каждый день.",
            cookMinutes = 45,
            servings = 5,
            difficulty = "Легко",
            calories = 240,
            imageKey = "soup",
            ingredients = listOf(
                "Курица или говядина на кости — 400 г",
                "Капуста белокочанная — 350 г",
                "Картофель — 3 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Томатная паста — 1 ст. л.",
                "Лавровый лист, соль, укроп — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Сварите бульон из мяса в 2.5 литрах воды, снимая пену.", timerMinutes = 25),
                RecipeStep(2, "Добавьте нарезанный картофель и нашинкованную капусту, варите до мягкости.", timerMinutes = 12),
                RecipeStep(3, "Обжарьте лук, морковь и томатную пасту на масле, переложите в суп и прокипятите с лавровым листом.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "meatball_soup_home",
            title = "Суп с фрикадельками и картошкой",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Лёгкий и быстрый домашний суп с сочными мясными шариками, который обожают и дети, и взрослые.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 270,
            imageKey = "soup",
            ingredients = listOf(
                "Фарш мясной или куриный — 300 г",
                "Картофель — 3 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Рис — 2 ст. л.",
                "Соль, перец, зелень — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Посолите и поперчите фарш, скатайте влажными руками небольшие фрикадельки."),
                RecipeStep(2, "В 2 литра кипящей воды опустите картофель и промытый рис, варите 8 минут.", timerMinutes = 8),
                RecipeStep(3, "Аккуратно опустите фрикадельки и пассерованные лук с морковью, варите до всплытия и готовности.", timerMinutes = 12),
                RecipeStep(4, "Посыпьте зеленью и снимите с плиты.")
            )
        ),
        RecipeItem(
            id = "pickle_rassolnik_home",
            title = "Домашний рассольник с перловкой",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Сытный традиционный суп с приятной кислинкой солёных огурцов, мягкой перловкой и сметаной.",
            cookMinutes = 55,
            servings = 5,
            difficulty = "Средне",
            calories = 290,
            imageKey = "soup",
            ingredients = listOf(
                "Говядина или курица — 400 г",
                "Перловая крупа — 70 г",
                "Огурцы солёные — 3 шт",
                "Картофель — 3 шт",
                "Морковь и лук — по 1 шт",
                "Огуречный рассол — 100 мл"
            ),
            steps = listOf(
                RecipeStep(1, "Заранее промытую перловку варите в бульоне до почти полной мягкости.", timerMinutes = 30),
                RecipeStep(2, "Добавьте кубики картофеля и варите ещё 10 минут.", timerMinutes = 10),
                RecipeStep(3, "Потушите на сковороде лук, морковь и тёртые солёные огурцы, добавьте в суп вместе с рассолом.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "charlotte_apple_pie_home",
            title = "Домашняя яблочная шарлотка к чаю",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Воздушный бисквитный пирог с сочными дольками яблок и лёгким ароматом корицы из 4 базовых продуктов.",
            cookMinutes = 45,
            servings = 6,
            difficulty = "Легко",
            calories = 290,
            imageKey = "table",
            ingredients = listOf(
                "Яблоки кисло-сладкие — 4 шт",
                "Яйца куриные — 4 шт",
                "Сахар — 160 г",
                "Мука пшеничная — 160 г",
                "Корица и сливочное масло для формы — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте яблоки дольками и выложите на дно смазанной маслом формы, посыпав корицей."),
                RecipeStep(2, "Взбейте яйца с сахаром миксером до пышной светлой пены.", timerMinutes = 5),
                RecipeStep(3, "Аккуратно вмешайте просеянную муку и залейте тестом яблоки."),
                RecipeStep(4, "Выпекайте в разогретой до 180°C духовке до золотистого цвета и сухой шпажки.", timerMinutes = 35)
            )
        ),
        RecipeItem(
            id = "berry_kissel_home",
            title = "Домашний ягодный кисель",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматный, в меру густой согревающий кисель из замороженных или свежих ягод — готов за 10 минут.",
            cookMinutes = 12,
            servings = 4,
            difficulty = "Легко",
            calories = 130,
            imageKey = "landscape",
            ingredients = listOf(
                "Ягоды (смородина, вишня или клюква) — 250 г",
                "Вода — 1 л",
                "Сахар — 4 ст. л.",
                "Крахмал картофельный — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Залейте ягоды 900 мл воды, добавьте сахар и проварите после закипания.", timerMinutes = 6),
                RecipeStep(2, "Разведите крахмал в оставшихся 100 мл холодной воды до однородности."),
                RecipeStep(3, "Тонкой струйкой влейте крахмал в кипящий отвар, помешивая, прогрейте до загустения.", timerMinutes = 2)
            )
        )
    )
}
