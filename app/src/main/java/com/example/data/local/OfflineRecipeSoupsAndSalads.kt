package com.example.data.local

import com.example.data.model.RecipeCategory
import com.example.data.model.RecipeCountry
import com.example.data.model.RecipeItem
import com.example.data.model.RecipeStep

object OfflineRecipeSoupsAndSalads {
    val recipes: List<RecipeItem> = listOf(
        // МИРОВЫЕ СУПЫ (SOUPS)
        RecipeItem(
            id = "ukha_salmon_russia",
            title = "Царская уха из форели с зеленью",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Кристально прозрачный ароматный рыбный бульон с филе форели, молодым картофелем и укропом.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 220,
            imageKey = "soup",
            ingredients = listOf(
                "Форель (стейки или филе) — 500 г",
                "Картофель — 3 шт",
                "Морковь — 1 шт",
                "Лук репчатый — 1 шт",
                "Лавровый лист, перец горошком, укроп — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите целую луковицу, морковь и нарезанный картофель в 1.5 л воды.", timerMinutes = 15),
                RecipeStep(2, "Выложите кусочки форели, лавровый лист и варите на тихом огне.", timerMinutes = 12),
                RecipeStep(3, "Добавьте свежий укроп и дайте настояться под крышкой.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "okroshka_kvass_russia",
            title = "Освежающая окрошка с редисом и зеленью",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.RUSSIA,
            description = "Классический летний холодный суп с хрустящими огурцами, редисом, перепелиными яйцами и горчичной заправкой.",
            cookMinutes = 20,
            servings = 4,
            difficulty = "Легко",
            calories = 195,
            imageKey = "soup",
            ingredients = listOf(
                "Свежие огурцы — 3 шт",
                "Редис — 150 г",
                "Яйца отварные — 4 шт",
                "Картофель отварной — 3 шт",
                "Квас или кефир со сметаной — 1 л",
                "Зелёный лук и укроп — 1 пучок"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте кубиками огурцы, редис, картофель и белки яиц."),
                RecipeStep(2, "Разотрите желтки с горчицей, солью и рубленым зелёным луком."),
                RecipeStep(3, "Соедините ингредиенты, залейте холодным квасом или кефиром и подайте со сметаной.")
            )
        ),
        RecipeItem(
            id = "minestrone_italy",
            title = "Итальянский овощной суп минестроне",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.ITALY,
            description = "Насыщенный тосканский суп из сезонных овощей, белой фасоли, мелкой пасты и свежего базилика.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 240,
            imageKey = "soup",
            ingredients = listOf(
                "Цукини и морковь — по 1 шт",
                "Томаты в собственном соку — 350 г",
                "Белая фасоль отварная — 150 г",
                "Мелкая паста диталини — 80 г",
                "Пармезан и базилик — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте лук, морковь, сельдерей и цукини на оливковом масле.", timerMinutes = 7),
                RecipeStep(2, "Добавьте томаты, 1 л овощного бульона и фасоль, варите до мягкости.", timerMinutes = 15),
                RecipeStep(3, "Всыпьте мелкую пасту и готовьте аль денте, подайте с тёртым пармезаном.", timerMinutes = 8)
            )
        ),
        RecipeItem(
            id = "bouillabaisse_france",
            title = "Прованский рыбный суп буйабес",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.FRANCE,
            description = "Ароматный средиземноморский суп с мидиями, белой рыбой, фенхелем, шафраном и чесночными гренками.",
            cookMinutes = 45,
            servings = 4,
            difficulty = "Средне",
            calories = 310,
            imageKey = "soup",
            ingredients = listOf(
                "Треска или морской окунь — 400 г",
                "Креветки и мидии — 300 г",
                "Фенхель и томаты — по 200 г",
                "Шафран и цедра апельсина — по щепотке",
                "Багет и чеснок — для гренок"
            ),
            steps = listOf(
                RecipeStep(1, "Пассеруйте фенхель, лук-порей, чеснок и томаты с шафраном.", timerMinutes = 8),
                RecipeStep(2, "Влейте 1.2 л рыбного бульона и проварите на среднем огне.", timerMinutes = 18),
                RecipeStep(3, "Добавьте рыбу и морепродукты, готовьте до раскрытия мидий и подайте с гренками.", timerMinutes = 6)
            )
        ),
        RecipeItem(
            id = "clam_chowder_usa",
            title = "Американский сливочный чаудер с морепродуктами",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.USA,
            description = "Густой согревающий суп Новой Англии с картофелем, кукурузой, тимьяном и нежными моллюсками.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Легко",
            calories = 340,
            imageKey = "soup",
            ingredients = listOf(
                "Морепродукты или мидии — 300 г",
                "Картофель — 3 шт",
                "Сливки 20% — 250 мл",
                "Кукуруза сладкая — 100 г",
                "Сельдерей, лук и тимьян — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Обжарьте лук и сельдерей на сливочном масле с ложкой муки.", timerMinutes = 5),
                RecipeStep(2, "Добавьте кубики картофеля и бульон, варите до мягкости.", timerMinutes = 15),
                RecipeStep(3, "Влейте сливки, выложите морепродукты и кукурузу, прогрейте.", timerMinutes = 5)
            )
        ),
        RecipeItem(
            id = "chikhirtma_georgia",
            title = "Грузинская нежная чихиртма с курицей",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.GEORGIA,
            description = "Шелковистый куриный суп без овощей, загущённый яично-лимонной заправкой и свежей кинзой.",
            cookMinutes = 40,
            servings = 4,
            difficulty = "Средне",
            calories = 260,
            imageKey = "soup",
            ingredients = listOf(
                "Куриные бёдра — 500 г",
                "Лук репчатый — 2 шт",
                "Желтки яичные — 3 шт",
                "Лимонный сок — 2 ст. л.",
                "Мука — 1 ст. л.",
                "Кинза свежая — 1 пучок"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите курицу с целой луковицей и процедите бульон.", timerMinutes = 25),
                RecipeStep(2, "Пассеруйте второй лук с мукой и добавьте в кипящий бульон.", timerMinutes = 6),
                RecipeStep(3, "Тонкой струйкой вмешайте взбитые с лимонным соком желтки, не доводя до кипения.")
            )
        ),
        RecipeItem(
            id = "tom_kha_gai_thailand",
            title = "Тайский кокосовый суп Том Кха Гай",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.THAILAND,
            description = "Нежный сливочный суп с куриным филе, галангалом, лемонграссом, вешенками и соком лайма.",
            cookMinutes = 25,
            servings = 3,
            difficulty = "Легко",
            calories = 315,
            imageKey = "soup",
            ingredients = listOf(
                "Кокосовое молоко — 400 мл",
                "Куриное филе — 300 г",
                "Бульон куриный — 400 мл",
                "Вешенки — 150 г",
                "Лемонграсс, имбирь и лайм — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Прогрейте бульон с лемонграссом и имбирём для аромата.", timerMinutes = 5),
                RecipeStep(2, "Влейте кокосовое молоко, добавьте нарезанную курицу и вешенки.", timerMinutes = 10),
                RecipeStep(3, "Заправьте соком лайма и украсьте свежей кинзой.")
            )
        ),
        RecipeItem(
            id = "tortilla_soup_mexico",
            title = "Мексиканский томатный суп с тортильей",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.MEXICO,
            description = "Яркий пряный суп с печёными томатами, чёрной фасолью, авокадо и хрустящими полосками тортильи.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 275,
            imageKey = "soup",
            ingredients = listOf(
                "Томаты протёртые — 500 г",
                "Куриное филе или фасоль — 250 г",
                "Кукуруза сладкая — 100 г",
                "Тортилья кукурузная — 2 шт",
                "Авокадо, лайм и кинза — для подачи"
            ),
            steps = listOf(
                RecipeStep(1, "Пассеруйте лук, чеснок и кумин, добавьте томаты и бульон.", timerMinutes = 15),
                RecipeStep(2, "Положите фасоль и кукурузу, проварите.", timerMinutes = 6),
                RecipeStep(3, "Подавайте с ломтиками авокадо и подсушенными полосками тортильи.")
            )
        ),
        RecipeItem(
            id = "avgolemono_greece",
            title = "Греческий лимонный суп Авголемоно",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.GREECE,
            description = "Солнечный бархатистый суп с орзо, курицей и воздушной лимонно-яичной эмульсией.",
            cookMinutes = 35,
            servings = 4,
            difficulty = "Средне",
            calories = 270,
            imageKey = "soup",
            ingredients = listOf(
                "Куриный бульон — 1.2 л",
                "Паста орзо или рис — 100 г",
                "Отварная курица — 250 г",
                "Яйца — 2 шт",
                "Лимонный сок — 60 мл"
            ),
            steps = listOf(
                RecipeStep(1, "Отварите орзо в кипящем курином бульоне до мягкости.", timerMinutes = 10),
                RecipeStep(2, "Взбейте яйца с лимонным соком и постепенно темперируйте горячим бульоном."),
                RecipeStep(3, "Верните смесь в кастрюлю на минимальном огне и подайте с укропом.")
            )
        ),
        RecipeItem(
            id = "frittatensuppe_austria",
            title = "Австрийский консоме с блинной лапшой",
            category = RecipeCategory.SOUPS,
            country = RecipeCountry.AUSTRIA,
            description = "Традиционный венский прозрачный бульон с тонкими полосками несладких блинчиков и шнитт-луком.",
            cookMinutes = 30,
            servings = 4,
            difficulty = "Легко",
            calories = 215,
            imageKey = "soup",
            ingredients = listOf(
                "Говяжий или куриный бульон — 1.2 л",
                "Яйца — 2 шт",
                "Молоко — 200 мл",
                "Мука — 100 г",
                "Зелёный лук — 20 г"
            ),
            steps = listOf(
                RecipeStep(1, "Испеките 4 тонких блинчика из яиц, молока, муки и щепотки соли.", timerMinutes = 10),
                RecipeStep(2, "Сверните остывшие блины рулетом и тонко нашинкуйте лапшой."),
                RecipeStep(3, "Выложите блинную соломку в тарелки, залейте кипящим бульоном и посыпьте луком.")
            )
        ),

        // САЛАТЫ (SALADS)
        RecipeItem(
            id = "nicoise_tuna_france",
            title = "Французский салат Нисуаз с тунцом",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.FRANCE,
            description = "Сбалансированный средиземноморский салат с тунцом, стручковой фасолью, перепелиными яйцами и оливками.",
            cookMinutes = 20,
            servings = 2,
            difficulty = "Легко",
            calories = 340,
            imageKey = "bowl",
            ingredients = listOf(
                "Тунец консервированный или гриль — 180 г",
                "Стручковая фасоль — 120 г",
                "Томаты черри — 120 г",
                "Яйца — 2 шт",
                "Оливки, горчица дижонская и оливковое масло — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Бланшируйте фасоль в подсоленной воде и отварите яйца.", timerMinutes = 6),
                RecipeStep(2, "Выложите на микс-салат томаты, фасоль, половинки яиц, оливки и тунца."),
                RecipeStep(3, "Заправьте винегретом из дижонской горчицы, масла и лимонного сока.")
            )
        ),
        RecipeItem(
            id = "caprese_burrata_italy",
            title = "Капрезе с розовыми томатами и бурратой",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.ITALY,
            description = "Сладкие спелые томаты, нежнейшая сливочная буррата, базилик и густой бальзамический крем.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 310,
            imageKey = "table",
            ingredients = listOf(
                "Розовые томаты — 300 г",
                "Сыр буррата или моцарелла — 150 г",
                "Свежий базилик — 15 г",
                "Оливковое масло Extra Virgin — 2 ст. л.",
                "Бальзамический крем — 1 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте томаты крупными ломтями и разложите на широком блюде."),
                RecipeStep(2, "В центр выложите шар бурраты и свежие листья базилика."),
                RecipeStep(3, "Полейте оливковым маслом, бальзамическим кремом и посыпьте морской солью.")
            )
        ),
        RecipeItem(
            id = "georgian_walnut_salad",
            title = "Грузинский салат с ореховой заправкой",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.GEORGIA,
            description = "Сочные томаты, хрустящие огурцы и красный лук под густым пряным соусом из грецкого ореха и уцхо-сунели.",
            cookMinutes = 12,
            servings = 2,
            difficulty = "Легко",
            calories = 245,
            imageKey = "bowl",
            ingredients = listOf(
                "Томаты — 250 г",
                "Огурцы — 200 г",
                "Грецкие орехи — 60 г",
                "Красный лук — 0.5 шт",
                "Кинза и винный уксус — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Измельчите грецкие орехи с чесноком, специями, уксусом и ложкой воды в пасту."),
                RecipeStep(2, "Крупно нарежьте томаты, огурцы, полукольца лука и кинзу."),
                RecipeStep(3, "Заправьте овощи ореховым соусом и сразу подавайте.")
            )
        ),
        RecipeItem(
            id = "som_tam_papaya_thailand",
            title = "Тайский хрустящий салат с манго и арахисом",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.THAILAND,
            description = "Освежающий кисло-сладкий салат из зелёного манго или папайи с черри, лаймом и жареным арахисом.",
            cookMinutes = 15,
            servings = 2,
            difficulty = "Легко",
            calories = 230,
            imageKey = "bowl",
            ingredients = listOf(
                "Плотный манго или папайя — 1 шт",
                "Томаты черри — 100 г",
                "Арахис жареный — 40 г",
                "Сок лайма и мёд — по 1.5 ст. л.",
                "Кинза и чили — по вкусу"
            ),
            steps = listOf(
                RecipeStep(1, "Нашинкуйте манго тонкой длинной соломкой."),
                RecipeStep(2, "Разомните в миске половинки черри с соком лайма, мёдом и чили."),
                RecipeStep(3, "Смешайте с манго, кинзой и посыпьте дроблёным арахисом.")
            )
        ),
        RecipeItem(
            id = "olivier_home_russia",
            title = "Праздничный домашний оливье с индейкой",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.RUSSIA,
            description = "Нежная лёгкая версия любимого салата с запечённой грудкой индейки, зелёным горошком и домашним соусом.",
            cookMinutes = 30,
            servings = 5,
            difficulty = "Легко",
            calories = 285,
            imageKey = "bowl",
            ingredients = listOf(
                "Филе индейки отварное — 300 г",
                "Картофель и морковь отварные — 3 / 1 шт",
                "Яйца — 3 шт",
                "Огурцы свежие и солёные — по 2 шт",
                "Зелёный горошек и сметанный соус — 150 г"
            ),
            steps = listOf(
                RecipeStep(1, "Нарежьте все отварные овощи, яйца, огурцы и индейку ровным мелким кубиком."),
                RecipeStep(2, "Добавьте зелёный горошек и свежий укроп."),
                RecipeStep(3, "Заправьте лёгким соусом из сметаны и горчицы и охладите.")
            )
        ),
        RecipeItem(
            id = "wakame_sesame_salad_japan",
            title = "Японский салат Чука с кунжутным соусом",
            category = RecipeCategory.SALADS,
            country = RecipeCountry.JAPAN,
            description = "Хрустящие морские водоросли вакаме с огурцом, белым кунжутом и кремовой ореховой заправкой гомадаре.",
            cookMinutes = 10,
            servings = 2,
            difficulty = "Легко",
            calories = 165,
            imageKey = "bowl",
            ingredients = listOf(
                "Водоросли вакаме — 150 г",
                "Огурец свежий — 1 шт",
                "Ореховый соус гомадаре — 3 ст. л.",
                "Кунжут белый и чёрный — 1 ст. л."
            ),
            steps = listOf(
                RecipeStep(1, "Замочите сухие или разморозьте готовые водоросли вакаме и обсушите."),
                RecipeStep(2, "Нарежьте огурец тонкой соломкой."),
                RecipeStep(3, "Заправьте ореховым соусом и посыпьте обжаренным кунжутом.")
            )
        )
    )
}
