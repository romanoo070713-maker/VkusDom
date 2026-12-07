package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeHomestyleCatalog {
    val recipes: List<RecipeItem> = listOf(
        RecipeItem(
            id = "semolina_porridge_home",
            title = "Манная каша на молоке",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Нежная домашняя манная каша без единого комочка со сливочным маслом — классический завтрак за 8 минут.",
            cookMinutes = 8,
            servings = 2,
            difficulty = "Легко",
            calories = 260,
            imageKey = "bowl",
            ingredients = listOf(
                "Молоко — 500 мл",
                "Манная крупа — 3 ст. л.",
                "Сахар — 1.5 ст. л.",
                "Соль — щепотка",
                "Масло сливочное — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Налейте молоко в кастрюлю, добавьте соль и сахар, доведите почти до кипения."),
                RecipeStep(2, "Тонкой струйкой всыпьте манку, постоянно энергично помешивая венчиком."),
                RecipeStep(3, "Варите на минимальном огне, не прекращая помешивать, до загустения.", timerMinutes = 4),
                RecipeStep(4, "Снимите с плиты, положите сливочное масло и дайте постоять под крышкой.", timerMinutes = 2)
            )
        ),
        RecipeItem(
            id = "hot_sandwiches_cheese_ham",
            title = "Горячие бутерброды с сыром и ветчиной",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Хрустящий батон с тянущимся расплавленным сыром, сочной ветчиной и помидором на сковороде или в духовке.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 370,
            imageKey = "table",
            ingredients = listOf(
                "Батон или тостовый хлеб — 4 ломтика",
                "Ветчина или варёная колбаса — 100 г",
                "Сыр твёрдый — 100 г",
                "Помидор — 1 шт",
                "Майонез или сметана — 1.5 ст. л.",
                "Масло сливочное — 10 г"
            ),
            steps = listOf(
                RecipeStep(1, "Смажьте ломтики хлеба тонким слоем майонеза или сливочного масла."),
                RecipeStep(2, "Выложите нарезанную ветчину и тонкие кружочки помидора."),
                RecipeStep(3, "Посыпьте или накройте всё ломтиками сыра."),
                RecipeStep(4, "Запеките в разогретой до 190°C духовке или под крышкой на тихой сковороде до расплавления сыра.", timerMinutes = 6)
            )
        ),
        RecipeItem(
            id = "fried_eggs_tomatoes_home",
            title = "Яичница-глазунья с помидорами",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Простая домашняя яичница с поджаренными сочными помидорами и свежим укропом.",
            cookMinutes = 8,
            servings = 1,
            difficulty = "Легко",
            calories = 280,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 3 шт",
                "Помидор — 1 крупный",
                "Масло сливочное или растительное — 1 ст. л.",
                "Свежий укроп — 1 веточка",
                "Соль и чёрный перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте помидор дольками или кружочками и обжарьте на разогретом масле.", timerMinutes = 2),
                RecipeStep(2, "Аккуратно разбейте яйца прямо к помидорам, не повреждая желток."),
                RecipeStep(3, "Посолите, поперчите и готовьте на слабом огне до схватывания белка.", timerMinutes = 4),
                RecipeStep(4, "Посыпьте рубленым укропом и подавайте с хлебом.")
            )
        ),
        RecipeItem(
            id = "fluffy_omelette_milk",
            title = "Пышный омлет на молоке",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Нежный высокий омлет из самых простых продуктов: только яйца, молоко, соль и сливочное масло.",
            cookMinutes = 12,
            servings = 2,
            difficulty = "Легко",
            calories = 290,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 4 шт",
                "Молоко — 120 мл",
                "Масло сливочное — 20 г",
                "Соль — 0.5 ч. л.",
                "Зелёный лук — по желанию"
            ),
            steps = listOf(
                RecipeStep(1, "Размешайте яйца с молоком и солью вилкой до однородности, не взбивая в пену."),
                RecipeStep(2, "Растопите сливочное масло на сковороде на среднем огне."),
                RecipeStep(3, "Влейте яичную смесь, закройте крышкой и уменьшите огонь до минимального.", timerMinutes = 7),
                RecipeStep(4, "Подавайте сразу, пока омлет пышный и горячий.")
            )
        ),
        RecipeItem(
            id = "sweet_milk_croutons_home",
            title = "Сладкие гренки с молоком и яйцом",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Румяные, мягкие внутри и сладкие домашние гренки из вчерашнего батона к утреннему чаю.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 340,
            imageKey = "table",
            ingredients = listOf(
                "Батон — 6 ломтиков",
                "Яйцо куриное — 2 шт",
                "Молоко — 100 мл",
                "Сахар — 2 ст. л.",
                "Масло растительное или сливочное — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте вилкой яйца с молоком и сахаром в широкой миске."),
                RecipeStep(2, "Окуните каждый ломтик батона в смесь на пару секунд с обеих сторон."),
                RecipeStep(3, "Обжарьте на среднем огне до аппетитной золотистой корочки.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "kefir_oladyi_home",
            title = "Пышные оладьи на кефире",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.RUSSIA,
            description = "Толстые, воздушные и не опадающие домашние оладушки, которые идеально подавать со сметаной или вареньем.",
            cookMinutes = 20,
            servings = 3,
            difficulty = "Легко",
            calories = 360,
            imageKey = "table",
            ingredients = listOf(
                "Кефир тёплый — 250 мл",
                "Мука пшеничная — 200 г",
                "Яйцо куриное — 1 шт",
                "Сахар — 2 ст. л.",
                "Сода — 0.5 ч. л.",
                "Соль — щепотка",
                "Масло для жарки — 3 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте тёплый кефир, яйцо, сахар и соль."),
                RecipeStep(2, "Всыпьте муку, перемешайте до густого теста, затем добавьте соду и дайте постоять.", timerMinutes = 5),
                RecipeStep(3, "Выкладывайте тесто ложкой на разогретую сковороду и жарьте под крышкой с двух сторон.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "cottage_cheese_casserole_home",
            title = "Творожная запеканка как в детстве",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.RUSSIA,
            description = "Нежная домашняя запеканка из творога и манки — вкусная и в тёплом, и в холодном виде со сгущёнкой или сметаной.",
            cookMinutes = 40,
            servings = 4,
            difficulty = "Легко",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Творог 5-9% — 500 г",
                "Яйца куриные — 2 шт",
                "Манная крупа — 3 ст. л.",
                "Сахар — 3 ст. л.",
                "Сметана — 2 ст. л.",
                "Ванильный сахар — 1 ч. л.",
                "Масло сливочное — 15 г"
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте творог, яйца, сахар, ванильный сахар, сметану и манку, оставьте набухнуть.", timerMinutes = 10),
                RecipeStep(2, "Смажьте форму сливочным маслом и выложите массу, разровняв верх."),
                RecipeStep(3, "Запекайте при 180°C до румяной золотистой корочки.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "vermicelli_chicken_soup_home",
            title = "Домашний куриный суп с вермишелью",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Лёгкий и уютный суп на прозрачном курином бульоне с картофелем, морковкой и мелкой вермишелью.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 220,
            imageKey = "soup",
            ingredients = listOf(
                "Куриное филе или голени — 350 г",
                "Картофель — 3 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Вермишель-паутинка — 60 г",
                "Соль, лавровый лист, укроп — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Залейте курицу 2 литрами воды, доведите до кипения, снимите пену и варите бульон.", timerMinutes = 20),
                RecipeStep(2, "Добавьте нарезанный кубиками картофель, мелко натёртую морковь и лук.", timerMinutes = 10),
                RecipeStep(3, "Всыпьте вермишель, добавьте лавровый лист и варите до готовности.", timerMinutes = 4),
                RecipeStep(4, "Посыпьте свежим укропом и подавайте горячим.")
            )
        ),
        RecipeItem(
            id = "mashed_potatoes_butter_home",
            title = "Воздушное картофельное пюре",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Нежнейшее домашнее пюре на горячем молоке со сливочным маслом без комочков.",
            cookMinutes = 25,
            servings = 4,
            difficulty = "Легко",
            calories = 250,
            imageKey = "bowl",
            ingredients = listOf(
                "Картофель — 800 г",
                "Молоко горячее — 150 мл",
                "Масло сливочное — 50 г",
                "Соль — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Очистите картофель, нарежьте одинаковыми кусками и залейте водой."),
                RecipeStep(2, "Посолите и варите после закипания до полной мягкости.", timerMinutes = 18),
                RecipeStep(3, "Слейте всю воду, подсушите картофель в кастрюле 30 секунд и разомните толкушкой."),
                RecipeStep(4, "Добавьте сливочное масло и влейте горячее молоко, тщательно взбейте до кремовой текстуры.")
            )
        ),
        RecipeItem(
            id = "fried_potatoes_onion_home",
            title = "Жареная картошка с луком и укропом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Ароматная картошка брусочками с румяной хрустящей корочкой, сладким жареным луком и укропом.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 340,
            imageKey = "bowl",
            ingredients = listOf(
                "Картофель — 700 г",
                "Лук репчатый — 1 шт",
                "Масло растительное — 4 ст. л.",
                "Укроп и чеснок — по вкусу",
                "Соль — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте картофель брусочками и обязательно обсушите бумажным полотенцем."),
                RecipeStep(2, "Выложите на хорошо разогретую сковороду с маслом и жарьте, не перемешивая первые 4 минуты.", timerMinutes = 8),
                RecipeStep(3, "Переверните, добавьте нарезанный полукольцами лук и обжаривайте до золотистости.", timerMinutes = 10),
                RecipeStep(4, "В самом конце посолите, добавьте рубленый чеснок и укроп.")
            )
        ),
        RecipeItem(
            id = "buckwheat_butter_onion_home",
            title = "Гречка с маслом и жареным луком",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Рассыпчатая домашняя гречка, томлённая с золотистым луком и сливочным маслом — вкусно и как гарнир, и как самостоятельное блюдо.",
            cookMinutes = 22,
            servings = 3,
            difficulty = "Легко",
            calories = 290,
            imageKey = "bowl",
            ingredients = listOf(
                "Гречневая крупа — 200 г",
                "Вода — 420 мл",
                "Лук репчатый — 1 шт",
                "Масло сливочное — 30 г",
                "Масло растительное — 1 ст. л.",
                "Соль — 0.5 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Промойте гречку, залейте водой в пропорции 1:2, посолите и варите на тихом огне под крышкой.", timerMinutes = 15),
                RecipeStep(2, "Тем временем обжарьте мелко нарезанный лук до золотистого цвета.", timerMinutes = 5),
                RecipeStep(3, "Смешайте готовую гречку со сливочным маслом и жареным луком.")
            )
        ),
        RecipeItem(
            id = "pasta_navy_style_home",
            title = "Макароны по-флотски по-домашнему",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Сытный быстрый ужин из доступных продуктов: любимые макароны, обжаренный фарш с луком и щепотка чёрного перца.",
            cookMinutes = 20,
            servings = 4,
            difficulty = "Легко",
            calories = 430,
            imageKey = "bowl",
            ingredients = listOf(
                "Макароны (рожки или перья) — 300 г",
                "Фарш мясной — 350 г",
                "Лук репчатый — 1 шт",
                "Масло растительное — 2 ст. л.",
                "Масло сливочное — 20 г",
                "Соль и чёрный перец — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите макароны в подсоленной воде согласно инструкции до готовности.", timerMinutes = 9),
                RecipeStep(2, "На сковороде обжарьте мелко нарезанный лук, добавьте фарш и жарьте, разбивая комочки.", timerMinutes = 10),
                RecipeStep(3, "Переложите макароны в сковороду к фаршу, добавьте сливочное масло, перец и прогрейте вместе.", timerMinutes = 2)
            )
        ),
        RecipeItem(
            id = "potato_draniki_home",
            title = "Хрустящие картофельные драники",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Простые домашние картофельные оладьи с хрустящими краями, которые лучше всего подавать со свежей сметаной.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 330,
            imageKey = "table",
            ingredients = listOf(
                "Картофель — 600 г",
                "Лук репчатый — 0.5 шт",
                "Яйцо куриное — 1 шт",
                "Мука пшеничная — 2 ст. л.",
                "Соль и перец — по вкусу",
                "Масло растительное — 4 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Натрите картофель и лук на мелкой тёрке, слегка отожмите лишний сок."),
                RecipeStep(2, "Вмешайте яйцо, муку, соль и чёрный перец до однородного теста."),
                RecipeStep(3, "Жарьте на среднем огне по 3-4 минуты с каждой стороны до румяной корочки.", timerMinutes = 12)
            )
        ),
        RecipeItem(
            id = "cucumber_tomato_sour_cream_salad",
            title = "Салат из огурцов и помидоров со сметаной",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Самый свежий и знакомый с детства летний салат с хрустящими огурцами, спелыми томатами, зелёным луком и сметаной.",
            cookMinutes = 7,
            servings = 2,
            difficulty = "Легко",
            calories = 140,
            imageKey = "bowl",
            ingredients = listOf(
                "Огурцы свежие — 2 шт",
                "Помидоры — 2 шт",
                "Лук зелёный и укроп — 25 г",
                "Сметана 15-20% — 2 ст. л.",
                "Соль — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Крупно нарежьте огурцы полукружиями, а помидоры дольками."),
                RecipeStep(2, "Мелко порубите зелёный лук и укроп."),
                RecipeStep(3, "Соедините овощи, посолите, заправьте сметаной и сразу подавайте.")
            )
        ),
        RecipeItem(
            id = "sprats_sandwich_home",
            title = "Бутерброды со шпротами и огурцом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Быстрая домашняя закуска на поджаренном ржаном или белом хлебе с лёгкой чесночной ноткой, шпротами и огурцом.",
            cookMinutes = 8,
            servings = 3,
            difficulty = "Легко",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Багет или чёрный хлеб — 6 ломтиков",
                "Шпроты в масле — 1 банка",
                "Огурец свежий или солёный — 1 шт",
                "Чеснок — 1 зубчик",
                "Майонез — 1.5 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Подсушите ломтики хлеба на сухой сковороде до лёгкого хруста.", timerMinutes = 3),
                RecipeStep(2, "Натрите тёплый хлеб зубчиком чеснока и тонко смажьте майонезом."),
                RecipeStep(3, "Выложите ломтики огурца и по 1-2 рыбки шпрот сверху.")
            )
        ),
        RecipeItem(
            id = "hot_cocoa_milk_home",
            title = "Домашнее какао на молоке",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.RUSSIA,
            description = "Уютное горячее какао с мягкой пенкой, насыщенным шоколадным вкусом и ванильным ароматом за 6 минут.",
            cookMinutes = 6,
            servings = 2,
            difficulty = "Легко",
            calories = 210,
            imageKey = "landscape",
            ingredients = listOf(
                "Молоко — 400 мл",
                "Какао-порошок — 2 ст. л.",
                "Сахар — 2 ст. л.",
                "Щепотка соли и ванилина"
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте какао, сахар и щепотку соли в сотейнике, влейте 3 ст. л. молока и разотрите в гладкую пасту."),
                RecipeStep(2, "Влейте оставшееся молоко, размешайте венчиком и нагрейте до первых пузырьков, не кипятя.", timerMinutes = 4),
                RecipeStep(3, "Разлейте по любимым кружкам и подавайте тёплым.")
            )
        )
    )

    val allRecipes: List<RecipeItem> =
        recipes +
            OfflineRecipeHomestyleExtraCatalog.recipes +
            OfflineRecipeHomestyleSavoryCatalog.recipes +
            OfflineRecipeHomestyleMoreA.recipes +
            OfflineRecipeHomestyleMoreB.recipes
}
