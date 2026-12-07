package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeWorldCatalog {
    val extraRecipes: List<RecipeItem> = listOf(
        // СЛАДКИЕ РУЛЕТЫ (SWEET ROLLS)
        RecipeItem(
            id = "kanelbullar_sweden",
            title = "Шведские рулеты с корицей «Канелбуллар»",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.SWEDEN,
            description = "Пряные сдобные рулетики с кардамоном, сливочным маслом, корицей и жемчужным сахаром.",
            cookMinutes = 50,
            servings = 8,
            difficulty = "Средне",
            calories = 340,
            imageKey = "table",
            ingredients = listOf(
                "Мука пшеничная — 450 г",
                "Молоко тёплое — 200 мл",
                "Дрожжи сухие — 7 г",
                "Масло сливочное — 90 г",
                "Сахар — 75 г",
                "Корица и молотый кардамон — по 1.5 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Замесите мягкое тесто из тёплого молока, дрожжей, сахара, масла, кардамона и муки."),
                RecipeStep(2, "Оставьте тесто подходить в тёплом месте под полотенцем.", timerMinutes = 30),
                RecipeStep(3, "Раскатайте пласт, смажьте маслом с корицей и сахаром, сверните в тугой рулет и нарежьте шайбами."),
                RecipeStep(4, "Выпекайте при 200°C до аппетитного золотистого цвета.", timerMinutes = 14)
            )
        ),
        RecipeItem(
            id = "cinnabon_rolls_usa",
            title = "Пышные рулеты синнабон со сливочным кремом",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.USA,
            description = "Мягчайшие тёплые рулеты с тростниковым сахаром, корицей и нежной глазурью из крем-чиза.",
            cookMinutes = 55,
            servings = 8,
            difficulty = "Средне",
            calories = 410,
            imageKey = "table",
            ingredients = listOf(
                "Мука — 500 г",
                "Молоко — 220 мл",
                "Яйца — 2 шт",
                "Тростниковый сахар — 130 г",
                "Творожный сыр — 150 г",
                "Сахарная пудра и корица — по 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Замесите сдобное дрожжевое тесто и оставьте его подняться.", timerMinutes = 30),
                RecipeStep(2, "Смажьте раскатанный пласт маслом, посыпьте корицей с тростниковым сахаром и сверните рулет."),
                RecipeStep(3, "Выпекайте рулетики при 180°C до румяности.", timerMinutes = 20),
                RecipeStep(4, "Взбейте творожный сыр с пудрой и покройте горячие булочки.")
            )
        ),
        RecipeItem(
            id = "makoviy_rulet_russia",
            title = "Домашний сдобный рулет с маком",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.RUSSIA,
            description = "Классический ароматный рулет с сочной маково-медовой начинкой и румяной глянцевой корочкой.",
            cookMinutes = 60,
            servings = 8,
            difficulty = "Средне",
            calories = 365,
            imageKey = "table",
            ingredients = listOf(
                "Мука пшеничная — 420 г",
                "Мак кондитерский — 180 г",
                "Молоко — 200 мл",
                "Мёд — 2 ст. л.",
                "Сливочное масло — 70 г",
                "Яйцо и сахар — по 1 шт / 80 г"
            ),
            steps = listOf(
                RecipeStep(1, "Запарьте мак в горячем молоке и протомите с мёдом до густой начинки.", timerMinutes = 12),
                RecipeStep(2, "Раскатайте подошедшее сдобное тесто, равномерно распределите маковую начинку."),
                RecipeStep(3, "Сверните рулет, смажьте желтком и выпекайте при 180°C.", timerMinutes = 28)
            )
        ),
        RecipeItem(
            id = "biscuit_roll_berry_france",
            title = "Французский бисквитный рулет с малиной",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.FRANCE,
            description = "Невесомый воздушный бисквит со взбитым кремом маскарпоне и свежей садовой малиной.",
            cookMinutes = 30,
            servings = 6,
            difficulty = "Средне",
            calories = 295,
            imageKey = "table",
            ingredients = listOf(
                "Яйца куриные — 4 шт",
                "Сахар — 110 г",
                "Мука — 90 г",
                "Сыр маскарпоне — 220 г",
                "Сливки 33% — 150 мл",
                "Малина свежая — 160 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте яйца с сахаром до плотной светлой пены, аккуратно вмешайте муку."),
                RecipeStep(2, "Выпекайте тонкий корж при 190°C, затем сверните тёплым в полотенце.", timerMinutes = 10),
                RecipeStep(3, "Взбейте маскарпоне со сливками, промажьте остывший корж, выложите малину и сверните рулет.")
            )
        ),
        RecipeItem(
            id = "matcha_swiss_roll_japan",
            title = "Японский рулет матча с кремом шантильи",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.JAPAN,
            description = "Шелковистый зелёный шифоновый бисквит с чаем матча и облаком сливочного крема.",
            cookMinutes = 35,
            servings = 6,
            difficulty = "Средне",
            calories = 280,
            imageKey = "bowl",
            ingredients = listOf(
                "Яйца — 4 шт",
                "Чай матча — 10 г",
                "Мука — 75 г",
                "Сахар — 90 г",
                "Сливки для взбивания 33% — 250 мл",
                "Сахарная пудра — 25 г"
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте белки до устойчивых пиков, желтки соедините с просеянной мукой и чаем матча."),
                RecipeStep(2, "Аккуратно объедините массы и выпекайте бисквит при 175°C.", timerMinutes = 14),
                RecipeStep(3, "Нанесите взбитые сливки с пудрой и сверните плотный охлаждённый рулет.")
            )
        ),
        RecipeItem(
            id = "nut_honey_roll_georgia",
            title = "Грузинский ореховый рулет с мёдом",
            category = RecipeCategory.SWEET_ROLLS,
            country = RecipeCountry.GEORGIA,
            description = "Хрустящее слоистое тесто с дробленым грецким орехом, душистым мёдом и кардамоном.",
            cookMinutes = 45,
            servings = 8,
            difficulty = "Легко",
            calories = 380,
            imageKey = "table",
            ingredients = listOf(
                "Тесто слоёное бездрожжевое — 400 г",
                "Грецкие орехи — 200 г",
                "Мёд цветочный — 4 ст. л.",
                "Корица и кардамон — по 0.5 ч. л.",
                "Желток — 1 шт"
            ),
            steps = listOf(
                RecipeStep(1, "Измельчите грецкие орехи, смешайте с мёдом и пряностями."),
                RecipeStep(2, "Раскатайте тесто, распределите ореховую смесь и сверните рулетом."),
                RecipeStep(3, "Сделайте надрезы, смажьте желтком и запекайте при 185°C.", timerMinutes = 25)
            )
        ),

        // МИРОВЫЕ СУПЫ (WORLD SOUPS)
        RecipeItem(
            id = "solyanka_russia",
            title = "Сборная мясная солянка с лимоном",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Густой наваристый суп с копчёностями, солёными огурцами, каперсами, маслинами и долькой лимона.",
            cookMinutes = 45,
            servings = 5,
            difficulty = "Средне",
            calories = 310,
            imageKey = "soup",
            ingredients = listOf(
                "Говяжий бульон — 1.5 л",
                "Отварная говядина и копчёная ветчина — по 200 г",
                "Огурцы солёные — 3 шт",
                "Томатная паста — 2 ст. л.",
                "Маслины и каперсы — 80 г",
                "Лимон и сметана — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте лук с томатной пастой и припустите нарезанные солёные огурцы.", timerMinutes = 8),
                RecipeStep(2, "Добавьте в кипящий бульон нарезанное мясо, зажарку, маслины и рассол."),
                RecipeStep(3, "Томите на малом огне для раскрытия вкуса и подайте с лимоном.", timerMinutes = 12)
            )
        ),
        RecipeItem(
            id = "kharcho_georgia",
            title = "Грузинский суп харчо с грецким орехом",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.GEORGIA,
            description = "Ароматный пряный суп с говядиной, рисом, соусом ткемали, хмели-сунели и свежей кинзой.",
            cookMinutes = 60,
            servings = 5,
            difficulty = "Средне",
            calories = 330,
            imageKey = "soup",
            ingredients = listOf(
                "Говяжья грудинка — 500 г",
                "Рис круглозёрный — 90 г",
                "Грецкие орехи — 70 г",
                "Соус ткемали — 3 ст. л.",
                "Хмели-сунели — 1.5 ч. л.",
                "Кинза и чеснок — 1 пучок"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите говядину до мягкости в подсоленной воде.", timerMinutes = 35),
                RecipeStep(2, "Всыпьте промытый рис и пассерованный лук с томатами.", timerMinutes = 12),
                RecipeStep(3, "Добавьте толчёные орехи, ткемали, хмели-сунели, чеснок и кинзу, прогрейте.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "ramen_miso_japan",
            title = "Японский мисо-рамэн с яйцом аджитама",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.JAPAN,
            description = "Насыщенный бульон на белой мисо-пасте с пшеничной лапшой, маринованным яйцом и кунжутом.",
            cookMinutes = 30,
            servings = 2,
            difficulty = "Средне",
            calories = 420,
            imageKey = "soup",
            ingredients = listOf(
                "Лапша рамэн — 180 г",
                "Бульон даси или куриный — 800 мл",
                "Паста мисо — 2.5 ст. л.",
                "Яйца куриные — 2 шт",
                "Кукуруза сладкая, нори и зелёный лук — по 40 г",
                "Кунжутное масло — 1 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Отварите яйца всмятку и остудите в ледяной воде.", timerMinutes = 6),
                RecipeStep(2, "Прогрейте бульон с имбирём и кунжутным маслом, растворите мисо-пасту вне кипения."),
                RecipeStep(3, "Отварите лапшу, разложите по пиалам, залейте бульоном и украсьте яйцом, нори и кукурузой.", timerMinutes = 4)
            )
        ),
        RecipeItem(
            id = "pho_bo_vietnam",
            title = "Вьетнамский суп Фо Бо с лаймом и мятой",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.VIETNAM,
            description = "Прозрачный пряный бульон с бадьяном и корицей, рисовой лапшой, тонкой говядиной и зеленью.",
            cookMinutes = 45,
            servings = 4,
            difficulty = "Средне",
            calories = 340,
            imageKey = "soup",
            ingredients = listOf(
                "Говяжья вырезка — 300 г",
                "Бульон говяжий — 1.4 л",
                "Рисовая лапша — 220 г",
                "Бадьян и палочка корицы — по 2 шт / 1 шт",
                "Рыбный соус — 2 ст. л.",
                "Мята, кинза, лайм и чили — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Проварите бульон со звёздочками бадьяном, корицей и обжаренным имбирём.", timerMinutes = 20),
                RecipeStep(2, "Замочите или отварите рисовую лапшу до мягкости.", timerMinutes = 5),
                RecipeStep(3, "Выложите лапшу и тонкие слайсы говядины в пиалы, залейте кипящим бульоном и добавьте зелень.")
            )
        ),
        RecipeItem(
            id = "french_onion_soup",
            title = "Французский луковый суп с гренкой грюйер",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.FRANCE,
            description = "Карамелизованный в сливочном масле лук, тимьян, говяжий бульон и запечённый багет с сыром.",
            cookMinutes = 50,
            servings = 4,
            difficulty = "Средне",
            calories = 360,
            imageKey = "soup",
            ingredients = listOf(
                "Лук репчатый — 700 г",
                "Сливочное масло — 50 г",
                "Бульон говяжий или овощной — 1 л",
                "Багет — 4 ломтика",
                "Сыр Грюйер или Эмменталь — 120 г",
                "Свежий тимьян — 3 веточки"
            ),
            steps = listOf(
                RecipeStep(1, "Медленно томите тонкие кольца лука в масле до карамельно-янтарного оттенка.", timerMinutes = 25),
                RecipeStep(2, "Влейте бульон, добавьте тимьян и проварите на тихом огне.", timerMinutes = 15),
                RecipeStep(3, "Разлейте по горшочкам, накройте багетом с тёртым сыром и запеките под грилем.", timerMinutes = 5)
            )
        ),

        // СЛАДКОЕ И ДЕСЕРТЫ (WORLD DESSERTS)
        RecipeItem(
            id = "tiramisu_italy",
            title = "Классический итальянский тирамису",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.ITALY,
            description = "Нежнейший крем с маскарпоне, печенье савоярди в свежесваренном эспрессо и горькое какао.",
            cookMinutes = 25,
            servings = 6,
            difficulty = "Легко",
            calories = 390,
            imageKey = "table",
            ingredients = listOf(
                "Сыр маскарпоне — 500 г",
                "Печенье савоярди — 250 г",
                "Свежесваренный эспрессо — 250 мл",
                "Яйца (желтки) — 4 шт",
                "Сахарная пудра — 90 г",
                "Какао-порошок — 2 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте желтки с сахарной пудрой на паровой бане или до пышного крема, соедините с маскарпоне."),
                RecipeStep(2, "Окунайте палочки савоярди на 1 секунду в остывший эспрессо и выложите слоями с кремом."),
                RecipeStep(3, "Уберите десерт в холодильник для пропитки и посыпьте какао перед подачей.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "apple_strudel_austria",
            title = "Венский яблочный штрудель с изюмом",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.AUSTRIA,
            description = "Тончайшее хрустящее тесто фило с ароматными печёными яблоками, корицей, ромом и миндалём.",
            cookMinutes = 45,
            servings = 6,
            difficulty = "Средне",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Тесто фило — 6 листов",
                "Яблоки — 700 г",
                "Изюм золотой — 70 г",
                "Миндальные лепестки — 40 г",
                "Сахар с корицей — 70 г",
                "Сливочное масло — 50 г"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте яблоки тонкими дольками и смешайте с изюмом, миндалём, сахаром и корицей."),
                RecipeStep(2, "Промажьте листы фило растопленным маслом, выложите начинку и сверните рулетом."),
                RecipeStep(3, "Выпекайте до золотистого хруста при 185°C.", timerMinutes = 30)
            )
        ),
        RecipeItem(
            id = "creme_brulee_france",
            title = "Французский крем-брюле с ванилью",
            category = RecipeCategory.DESSERTS,
            country = RecipeCountry.FRANCE,
            description = "Шёлковый заварной сливочный крем с натуральной ванилью под тонкой хрустящей корочкой карамели.",
            cookMinutes = 45,
            servings = 4,
            difficulty = "Средне",
            calories = 350,
            imageKey = "bowl",
            ingredients = listOf(
                "Сливки 33% — 450 мл",
                "Желтки яичные — 5 шт",
                "Сахар — 75 г",
                "Ванильный экстракт или стручок — 1 ч. л.",
                "Тростниковый сахар для корочки — 4 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Прогрейте сливки с ванилью, не доводя до кипения."),
                RecipeStep(2, "Взбейте желтки с сахаром, тонкой струйкой влейте тёплые сливки."),
                RecipeStep(3, "Выпекайте в рамекинах на водяной бане при 150°C.", timerMinutes = 32),
                RecipeStep(4, "Охладите, посыпьте тростниковым сахаром и карамелизуйте горелкой.")
            )
        ),

        // ЗАВТРАКИ, ОСНОВНЫЕ И НАПИТКИ МИРА
        RecipeItem(
            id = "japanese_souffle_pancakes",
            title = "Воздушные японские панкейки-суфле",
            category = RecipeCategory.BREAKFAST,
            country = RecipeCountry.JAPAN,
            description = "Невероятно высокие и мягкие облачные оладьи, тающие во рту, с кленовым сиропом и ягодами.",
            cookMinutes = 22,
            servings = 2,
            difficulty = "Средне",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Яйца — 2 шт",
                "Молоко — 25 мл",
                "Мука пшеничная — 35 г",
                "Сахар — 30 г",
                "Ваниль и разрыхлитель — по 0.5 ч. л."
            ),
            steps = listOf(
                RecipeStep(1, "Взбейте белки с сахаром в глянцевую плотную меренгу."),
                RecipeStep(2, "Смешайте желтки с молоком, ванилью и мукой, затем аккуратно введите меренгу."),
                RecipeStep(3, "Выложите башенками на сковороду с каплей воды и готовьте под крышкой.", timerMinutes = 9)
            )
        ),
        RecipeItem(
            id = "mushroom_risotto_italy",
            title = "Кремовое ризотто с белыми грибами",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.ITALY,
            description = "Классическое итальянское блюдо из риса арборио с лесными грибами, пармезаном и тимьяном.",
            cookMinutes = 35,
            servings = 3,
            difficulty = "Средне",
            calories = 460,
            imageKey = "bowl",
            ingredients = listOf(
                "Рис арборио — 240 г",
                "Шампиньоны и белые грибы — 300 г",
                "Горячий овощной бульон — 900 мл",
                "Пармезан — 60 г",
                "Масло сливочное — 40 г",
                "Лук-шалот и тимьян — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте лук-шалот с грибами и тимьяном, всыпьте рис и прогрейте до прозрачности.", timerMinutes = 5),
                RecipeStep(2, "Добавляйте горячий бульон по половнику, постоянно помешивая.", timerMinutes = 18),
                RecipeStep(3, "Снимите с огня и энергично вмешайте холодное сливочное масло и тёртый пармезан.")
            )
        ),
        RecipeItem(
            id = "chakhokhbili_georgia",
            title = "Грузинское чахохбили с томатами и кинзой",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.GEORGIA,
            description = "Сочная курица, тушённая в собственном соку со спелыми томатами, сладким перцем, базиликом и кинзой.",
            cookMinutes = 40,
            servings = 4,
            difficulty = "Легко",
            calories = 370,
            imageKey = "bowl",
            ingredients = listOf(
                "Куриные бёдра или голени — 700 г",
                "Томаты спелые — 500 г",
                "Лук репчатый — 2 шт",
                "Сладкий перец — 1 шт",
                "Хмели-сунели — 1 ч. л.",
                "Кинза и базилик — 1 пучок"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте курицу на сухой горячей сковороде до румяной корочки.", timerMinutes = 10),
                RecipeStep(2, "Добавьте полукольца лука и пассеруйте до мягкости.", timerMinutes = 6),
                RecipeStep(3, "Выложите рубленые томаты, перец, специи и тушите под крышкой.", timerMinutes = 18)
            )
        ),
        RecipeItem(
            id = "quesadilla_chicken_mexico",
            title = "Хрустящая мексиканская кесадилья",
            category = RecipeCategory.MAINS,
            country = RecipeCountry.MEXICO,
            description = "Золотистая лепёшка тортилья с пряной курицей, сладкой кукурузой, чеддером и соусом сальса.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 450,
            imageKey = "table",
            ingredients = listOf(
                "Лепёшки тортилья — 4 шт",
                "Куриное филе — 250 г",
                "Сыр чеддер — 150 г",
                "Кукуруза и красная фасоль — по 80 г",
                "Сладкий перец и лайм — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте нарезанную курицу со специями, перцем и кукурузой.", timerMinutes = 7),
                RecipeStep(2, "Выложите начинку и тёртый чеддер на половину тортильи и сложите пополам."),
                RecipeStep(3, "Подрумяньте кесадильи на сухой сковороде с обеих сторон до расплавления сыра.", timerMinutes = 4)
            )
        ),
        RecipeItem(
            id = "sea_buckthorn_tea_russia",
            title = "Облепиховый согревающий чай с мёдом",
            category = RecipeCategory.DRINKS,
            country = RecipeCountry.RUSSIA,
            description = "Яркий витаминный напиток из протёртой облепихи, апельсина, имбиря, корицы и липового мёда.",
            cookMinutes = 8,
            servings = 2,
            difficulty = "Легко",
            calories = 95,
            imageKey = "landscape",
            ingredients = listOf(
                "Облепиха свежая или замороженная — 150 г",
                "Апельсин — 0.5 шт",
                "Мёд — 2 ст. л.",
                "Корень имбиря — 10 г",
                "Вода горячая — 500 мл"
            ),
            steps = listOf(
                RecipeStep(1, "Разомните облепиху в заварочном чайнике до выделения сока."),
                RecipeStep(2, "Добавьте ломтики апельсина, тёртый имбирь, залейте горячей водой и настаивайте.", timerMinutes = 5),
                RecipeStep(3, "Добавьте мёд и подавайте тёплым.")
            )
        )
    )
}
