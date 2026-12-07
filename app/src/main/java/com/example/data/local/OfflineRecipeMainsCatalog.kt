package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeMainsCatalog {
    val recipes: List<RecipeItem> = listOf(
        RecipeItem(
            id = "beef_stroganoff_russia",
            title = "Классический бефстроганов со сметаной",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Нежнейшие полоски говядины, томлённые в сливочно-горчичном соусе с обжаренными шампиньонами.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Средне",
            calories = 460,
            imageKey = "bowl",
            ingredients = listOf(
                "Говяжья вырезка — 500 г",
                "Шампиньоны — 200 г",
                "Лук репчатый — 1 шт",
                "Сметана 20% — 200 г",
                "Горчица мягкая — 1 ч. л.",
                "Масло сливочное — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Быстро обжарьте тонкие брусочки говядины на раскалённой сковороде и отложите.", timerMinutes = 4),
                RecipeStep(2, "Обжарьте лук и грибы до румяности, добавьте ложку муки и сметану с горчицей.", timerMinutes = 7),
                RecipeStep(3, "Верните мясо в соус и прогрейте на тихом огне, не доводя до бурного кипения.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "pelmeni_home_russia",
            title = "Домашние уральские пельмени",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.RUSSIA,
            description = "Сочные пельмени ручной лепки на тонком заварном тесте с говядиной, свининой и сливочным маслом.",
            cookMinutes = 60,
            servings = 6,
            difficulty = "Средне",
            calories = 430,
            imageKey = "bowl",
            ingredients = listOf(
                "Мука — 450 г",
                "Кипяток и яйцо — 200 мл / 1 шт",
                "Фарш домашний — 500 г",
                "Лук репчатый — 1 шт",
                "Сливочное масло и сметана — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Замесите гладкое заварное тесто и оставьте отдохнуть под плёнкой.", timerMinutes = 20),
                RecipeStep(2, "Соедините фарш с тёртым луком, ледяной водой, солью и чёрным перцем."),
                RecipeStep(3, "Слепите пельмени и отварите в подсоленной воде с лавровым листом.", timerMinutes = 7)
            )
        ),
        RecipeItem(
            id = "kottbullar_meatballs_sweden",
            title = "Шведские фрикадельки «Кёттбуллар» в соусе",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.SWEDEN,
            description = "Румяные сливочные фрикадельки с картофельным пюре, густым сливочным грейви и брусничным джемом.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 490,
            imageKey = "bowl",
            ingredients = listOf(
                "Фарш говяжий — 500 г",
                "Сухари панировочные — 50 г",
                "Сливки 20% — 200 мл",
                "Бульон говяжий — 200 мл",
                "Брусничный соус — 3 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Смешайте фарш с замоченными в молоке сухарями, луком и мускатным орехом."),
                RecipeStep(2, "Сформируйте шарики и обжарьте на сливочном масле до румяной корочки.", timerMinutes = 10),
                RecipeStep(3, "В ту же сковороду влейте бульон со сливками, загустите соус и подайте с брусникой.", timerMinutes = 6)
            )
        ),
        RecipeItem(
            id = "carbonara_classic_italy",
            title = "Римская паста карбонара с пекорино",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.ITALY,
            description = "Истинно шелковистый соус из яичных желтков, выдержанного сыра пекорино и свежемолотого перца без сливок.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Средне",
            calories = 540,
            imageKey = "table",
            ingredients = listOf(
                "Спагетти — 200 г",
                "Гуанчале или бекон — 120 г",
                "Желтки яичные — 3 шт",
                "Сыр пекорино или пармезан — 60 г",
                "Свежемолотый чёрный перец — 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте ломтики бекона до золотистой хрустящей текстуры.", timerMinutes = 5),
                RecipeStep(2, "Отварите спагетти аль денте, сохранив 80 мл воды от варки.", timerMinutes = 9),
                RecipeStep(3, "Вне огня соедините горячую пасту со смесью желтков, тёртого сыра и воды до крема.")
            )
        ),
        RecipeItem(
            id = "lasagna_bolognese_italy",
            title = "Запечённая лазанья Болоньезе с бешамель",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.ITALY,
            description = "Слои нежной пасты с насыщенным мясным рагу, бархатным соусом бешамель и румяной сырной корочкой.",
            cookMinutes = 70,
            servings = 6,
            difficulty = "Средне",
            calories = 510,
            imageKey = "table",
            ingredients = listOf(
                "Листы лазаньи — 12 шт",
                "Говяжий фарш — 500 г",
                "Томаты протёртые — 450 г",
                "Молоко и масло — 500 мл / 50 г",
                "Моцарелла и пармезан — 200 г"
            ),
            steps = listOf(
                RecipeStep(1, "Потушите говяжий фарш с овощами и томатным соусом.", timerMinutes = 25),
                RecipeStep(2, "Сварите сливочный соус бешамель из масла, муки и тёплого молока.", timerMinutes = 7),
                RecipeStep(3, "Соберите слои в форме, посыпьте сыром и запекайте при 185°C.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "ratatouille_provence_france",
            title = "Прованский запечённый рататуй",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.FRANCE,
            description = "Эффектная овощная спираль из баклажанов, цукини и томатов на душистом томатно-перечном соусе с травами.",
            cookMinutes = 55,
            servings = 4,
            difficulty = "Легко",
            calories = 220,
            imageKey = "bowl",
            ingredients = listOf(
                "Баклажаны и цукини — по 2 шт",
                "Томаты сливовидные — 4 шт",
                "Перец сладкий — 2 шт",
                "Чеснок и прованские травы — по вкусу",
                "Оливковое масло — 4 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Приготовьте основу: потушите мелко нарезанный перец, лук и томаты до соуса.", timerMinutes = 15),
                RecipeStep(2, "Тонкими кружочками выложите баклажаны, цукини и томаты поверх соуса по спирали."),
                RecipeStep(3, "Сбрызните маслом с травами и запекайте под фольгой при 180°C.", timerMinutes = 35)
            )
        ),
        RecipeItem(
            id = "duck_confit_france",
            title = "Французская утиная ножка с яблоками и тимьяном",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.FRANCE,
            description = "Хрустящая карамельная кожица и тающее мясо утки, запечённое с розмарином и печёными яблоками.",
            cookMinutes = 75,
            servings = 2,
            difficulty = "Средне",
            calories = 530,
            imageKey = "table",
            ingredients = listOf(
                "Утиные ножки — 2 шт",
                "Яблоки кисло-сладкие — 2 шт",
                "Чеснок — 4 зубчика",
                "Тимьян и розмарин — 4 веточки",
                "Мёд и бальзамик — по 1 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Натрите ножки солью, чесноком и травами, обжарьте кожей вниз для вытапливания жира.", timerMinutes = 8),
                RecipeStep(2, "Выложите дольки яблок рядом и запекайте под крышкой при 175°C.", timerMinutes = 45),
                RecipeStep(3, "Смажьте мёдом и подрумяньте без крышки до хруста.", timerMinutes = 10)
            )
        ),
        RecipeItem(
            id = "khachapuri_ajaruli_georgia",
            title = "Хачапури по-аджарски с сыром и яйцом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.GEORGIA,
            description = "Румяная лодочка из мягкого сдобного теста, наполненная расплавленным сулугуни, желтком и сливочным маслом.",
            cookMinutes = 40,
            servings = 2,
            difficulty = "Средне",
            calories = 560,
            imageKey = "table",
            ingredients = listOf(
                "Тесто дрожжевое — 320 г",
                "Сыр сулугуни и имеретинский — 280 г",
                "Яйца куриные — 2 шт",
                "Масло сливочное — 30 г"
            ),
            steps = listOf(
                RecipeStep(1, "Сформируйте из теста две лодочки с высокими сырными бортиками."),
                RecipeStep(2, "Наполните середину тёртой смесью сыров и выпекайте при 210°C.", timerMinutes = 15),
                RecipeStep(3, "За 3 минуты до готовности влейте по желтку в центр и добавьте кусочек масла.")
            )
        ),
        RecipeItem(
            id = "katsu_curry_japan",
            title = "Японский тонкацу-карри с хрустящей курицей",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.JAPAN,
            description = "Хрустящая куриная отбивная в сухарях панко на паровом рисе под ароматным пряно-сладким японским карри.",
            cookMinutes = 35,
            servings = 3,
            difficulty = "Легко",
            calories = 550,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриная грудка — 400 г",
                "Сухари панко — 80 г",
                "Рис круглозёрный — 200 г",
                "Паста или блоки японского карри — 60 г",
                "Морковь и картофель — по 1 шт"
            ),
            steps = listOf(
                RecipeStep(1, "Потушите морковь, лук и картофель в бульоне и растворите соус карри.", timerMinutes = 15),
                RecipeStep(2, "Запанируйте куриное филе в яйце и сухарях панко, обжарьте до золотистого хруста.", timerMinutes = 7),
                RecipeStep(3, "Нарежьте шницель полосками, выложите на рис и полейте соусом карри.")
            )
        ),
        RecipeItem(
            id = "pad_thai_shrimp_thailand",
            title = "Тайский Пад Тай с креветками и арахисом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.THAILAND,
            description = "Рисовая лапша в кисло-сладком тамариндовом соусе с королевскими креветками, яйцом, ростками и лаймом.",
            cookMinutes = 25,
            servings = 2,
            difficulty = "Средне",
            calories = 470,
            imageKey = "bowl",
            ingredients = listOf(
                "Рисовая лапша — 180 г",
                "Креветки очищенные — 240 г",
                "Яйца — 2 шт",
                "Соус тамариндовый или пад тай — 4 ст. л.",
                "Жареный арахис, зелёный лук и лайм — 50 г"
            ),
            steps = listOf(
                RecipeStep(1, "Замочите рисовую лапшу в тёплой воде до гибкости.", timerMinutes = 10),
                RecipeStep(2, "В воке обжарьте креветки, отодвиньте и скрамблируйте яйца."),
                RecipeStep(3, "Добавьте лапшу и соус пад тай, быстро прогрейте 3 минуты и посыпьте арахисом.")
            )
        ),
        RecipeItem(
            id = "green_curry_chicken_thailand",
            title = "Тайское зелёное карри с курицей и базиликом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.THAILAND,
            description = "Шелковистый кокосовый соус на ароматной зелёной пасте карри с баклажанами, курицей и жасминовым рисом.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 460,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриное филе — 400 г",
                "Кокосовое молоко — 400 мл",
                "Паста зелёного карри — 2 ст. л.",
                "Стручковая фасоль и сладкий перец — 150 г",
                "Рис жасмин и базилик — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте пасту зелёного карри в ложке густых кокосовых сливок до аромата.", timerMinutes = 2),
                RecipeStep(2, "Влейте оставшееся молоко, добавьте кусочки курицы и тушите.", timerMinutes = 12),
                RecipeStep(3, "Положите овощи, прогрейте 5 минут и подайте с жасминовым рисом.")
            )
        ),
        RecipeItem(
            id = "bun_cha_vietnam",
            title = "Вьетнамский Бун Ча с карамельными тефтелями",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.VIETNAM,
            description = "Ароматные жареные тефтельки с рисовой вермишелью бун, маринованной морковью и зеленью.",
            cookMinutes = 30,
            servings = 3,
            difficulty = "Средне",
            calories = 430,
            imageKey = "bowl",
            ingredients = listOf(
                "Свиной или куриный фарш — 400 г",
                "Рисовая вермишель — 200 г",
                "Рыбный соус и лайм — по 2 ст. л.",
                "Морковь и огурец — 150 г",
                "Мята, кинза и чеснок — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Сформируйте плоские тефтельки с чесноком и рыбным соусом, запеките под грилем.", timerMinutes = 14),
                RecipeStep(2, "Отварите рисовую вермишель и смешайте с зеленью.", timerMinutes = 4),
                RecipeStep(3, "Подавайте тефтели в тёплом кисло-сладком соусе с вермишелью и хрустящими овощами.")
            )
        ),
        RecipeItem(
            id = "tacos_al_pastor_mexico",
            title = "Мексиканские тако с курицей и ананасом",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.MEXICO,
            description = "Сочная пряная курица в маринаде с ананасом гриль, авокадо и кинзой на тёплых тортильях.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 410,
            imageKey = "table",
            ingredients = listOf(
                "Мини-тортильи — 6 шт",
                "Куриное бедро — 400 г",
                "Ананас свежий или консервированный — 150 г",
                "Авокадо и красный лук — 1 / 0.5 шт",
                "Паприка, кумин и сок лайма — по 1 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Замаринуйте нарезанную курицу в паприке, кумине и соке лайма."),
                RecipeStep(2, "Обжарьте курицу с кусочками ананаса на сильном огне до карамелизации.", timerMinutes = 8),
                RecipeStep(3, "Выложите начинку на подогретые тортильи с кубиками авокадо и кинзой.")
            )
        ),
        RecipeItem(
            id = "mac_and_cheese_usa",
            title = "Запечённый Мак-энд-Чиз с хрустящей корочкой",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.USA,
            description = "Шелковистый сырный соус на выдержанном чеддере и грюйере с пастой рожки и золотистой крошкой панко.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 530,
            imageKey = "table",
            ingredients = listOf(
                "Паста рожки — 300 г",
                "Сыр чеддер — 200 г",
                "Сыр моцарелла или грюйер — 100 г",
                "Молоко и масло — 450 мл / 40 г",
                "Сухари панко — 40 г"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите пасту на 2 минуты меньше готовности.", timerMinutes = 7),
                RecipeStep(2, "Приготовьте сырный бешамель из масла, муки, молока и тёртых сыров."),
                RecipeStep(3, "Смешайте с пастой, посыпьте панко и запекайте до золотистой корочки.", timerMinutes = 15)
            )
        ),
        RecipeItem(
            id = "moussaka_eggplant_greece",
            title = "Греческая запечённая мусака с баклажанами",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.GREECE,
            description = "Сочная многослойная запеканка из запечённых баклажанов, пряного мясного рагу с корицей и соуса бешамель.",
            cookMinutes = 70,
            servings = 6,
            difficulty = "Средне",
            calories = 450,
            imageKey = "table",
            ingredients = listOf(
                "Баклажаны — 3 шт",
                "Фарш говяжий или бараний — 500 г",
                "Томаты протёртые — 350 г",
                "Соус бешамель — 450 мл",
                "Корица и орегано — по 0.5 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Запеките слайсы баклажанов в духовке с оливковым маслом.", timerMinutes = 18),
                RecipeStep(2, "Потушите фарш с луком, томатами, корицей и орегано.", timerMinutes = 15),
                RecipeStep(3, "Соберите слои с бешамелем сверху и запекайте при 185°C.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "wiener_schnitzel_austria",
            title = "Венский хрустящий шницель с лимоном",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.AUSTRIA,
            description = "Тончайшее отбивное филе с воздушной волнистой золотистой панировкой, картофельным салатом и лимоном.",
            cookMinutes = 25,
            servings = 2,
            difficulty = "Средне",
            calories = 480,
            imageKey = "table",
            ingredients = listOf(
                "Филе индейки или телятины — 350 г",
                "Яйца — 2 шт",
                "Мука и мелкие сухари — по 70 г",
                "Масло для жарки — 60 мл",
                "Лимон — 1 шт"
            ),
            steps = listOf(
                RecipeStep(1, "Отбейте филе между плёнкой до толщины 4 мм."),
                RecipeStep(2, "Запанируйте последовательно в муке, взбитом яйце и сухарях без прижимания."),
                RecipeStep(3, "Обжарьте в горячем масле, поливая сверху ложкой до пузырчатой корочки.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "salmon_teriyaki_udon_japan",
            title = "Удон с лососем, шиитаке и бок-чоем",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.JAPAN,
            description = "Упругая толстая пшеничная лапша в глянцевом соусе унаги с кусочками лосося и грибами.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 495,
            imageKey = "bowl",
            ingredients = listOf(
                "Лапша удон — 300 г",
                "Филе лосося — 250 г",
                "Грибы шиитаке или шампиньоны — 120 г",
                "Соус унаги или терияки — 4 ст. л.",
                "Кунжут и зелёный лук — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте кусочки лосося и нарезанные грибы на сильном огне.", timerMinutes = 5),
                RecipeStep(2, "Добавьте удон и соус, прогрейте, аккуратно перемешивая.", timerMinutes = 4),
                RecipeStep(3, "Посыпьте кунжутом и свежим зелёным луком.")
            )
        ),
        RecipeItem(
            id = "gnocchi_sage_butter_italy",
            title = "Картофельные ньокки в шалфейном масле",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.ITALY,
            description = "Мягкие домашние ньокки в орехово-сливочном соусе с хрустящими листьями шалфея и пармезаном.",
            cookMinutes = 30,
            servings = 3,
            difficulty = "Легко",
            calories = 430,
            imageKey = "table",
            ingredients = listOf(
                "Ньокки картофельные — 450 г",
                "Масло сливочное — 60 г",
                "Свежий шалфей — 10 листьев",
                "Пармезан тёртый — 50 г",
                "Мускатный орех — щепотка"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите ньокки в кипящей подсоленной воде до всплытия.", timerMinutes = 3),
                RecipeStep(2, "Растопите сливочное масло до лёгкого орехового аромата с листьями шалфея.", timerMinutes = 3),
                RecipeStep(3, "Переложите ньокки в сковороду с ложкой воды от варки и пармезаном.")
            )
        )
    )
}
