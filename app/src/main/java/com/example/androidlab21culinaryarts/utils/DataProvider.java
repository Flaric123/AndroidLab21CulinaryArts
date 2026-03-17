package com.example.androidlab21culinaryarts.utils;

import androidx.annotation.Nullable;

import com.example.androidlab21culinaryarts.R;
import com.example.androidlab21culinaryarts.models.RecipeModel;
import com.example.androidlab21culinaryarts.models.TimerModel;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class DataProvider {
    List<RecipeModel> modelList= Arrays.asList(
            new RecipeModel("ru",
                    "Солянка",
                    "Русская",
                    "обед",
                    "картофель, Куриные бедрышки, колбаса, свинина отварная, огурцы солёные, лук репчатый, томат-паста, масло растительное, сметана, лимон, маслины, зелень",
                    new String[]{"Подготовьте необходимые продукты.",
                            "Сварите из мяса курицы бульон. Для этого мясо вымойте, залейте холодной водой, доведите до кипения. Снимите пену шумовкой. Варите мясо на небольшом огне под крышкой 1 час. Готовое мясо достаньте из бульона и оставьте остывать.",
                            "Пока варится курица, почистите, вымойте и нарежьте ломтиками картофель.",
                            "Картофель выложите в кастрюлю, залейте водой и варите минут 10-15, до готовности.",
                            "С готового картофеля слейте воду.",
                            "Репчатый лук очистите, вымойте, нашинкуйте.",
                            "Разогрейте сковороду, налейте растительное масло. В горячее масло выложите лук.",
                            "Лук обжарьте на среднем огне, помешивая, 1-2 минуты.",
                                    "Затем добавьте томатную пасту и немного бульона, перемешайте и тушите 1 минуту на небольшом огне.",
                            "Огурцы при желании очистите, разрежьте на две части, каждую нарежьте ломтиками толщиной 2—3 мм.",
                            "Огурцы припустите в небольшом количестве бульона (на минимальном огне под крышкой, 10 минут).",
                            "Вареное мясо, колбасу, сосиски, вареную или копченую свинину и т.п. нарежьте тонкими ломтиками или соломкой.",
                            "Мясные продукты выложите в готовый бульон вместе с обжареным луком, добавьте огурцы, лавровый лист и варите 5-10 минут.\n" +
                                    "Затем добавьте отваренный картофель и перемешайте.\n" +
                                    "Солянка домашняя готова!",
                            "При подаче к столу в каждую порцию добавьте сметану, немного рубленой зелени, если есть — ломтик лимона, несколько маслин или каперсов.\n" +
                                    "Приятного аппетита!"
                    },
                    R.raw.solyanka_ru,
                    R.raw.solyanka,
                    new TimerModel[]{
                            new TimerModel(8,10, R.raw.timer1),
                            new TimerModel(4,600,R.raw.timer2),
                    }),
            new RecipeModel("fr",
                    "Solyanka",
                    "Russe",
                    "déjeuner",
                    "pommes de terre, cuisses de poulet, saucisse, porc bouilli, cornichons salés, oignon, pâte de tomate, huile végétale, crème aigre, citron, olives, herbes",
                    new String[]{"Préparez les ingrédients nécessaires.",
                            "Faites bouillir un bouillon de poulet. Pour cela, lavez la viande, couvrez-la d'eau froide, portez à ébullition. Retirez l'écume avec une écumoire. Faites cuire la viande à feu doux sous couvercle pendant 1 heure. Retirez la viande cuite du bouillon et laissez-la refroidir.",
                            "Pendant que le poulet cuit, épluchez, lavez et coupez les pommes de terre en tranches.",
                            "Mettez les pommes de terre dans une casserole, couvrez d'eau et faites cuire 10-15 minutes, jusqu'à ce qu'elles soient tendres.",
                            "Égouttez l'eau des pommes de terre cuites.",
                            "Épluchez et lavez l'oignon, hachez-le.",
                            "Faites chauffer une poêle, versez de l'huile végétale. Mettez l'oignon dans l'huile chaude.",
                            "Faites revenir l'oignon à feu moyen en remuant pendant 1-2 minutes.",
                            "Ajoutez ensuite de la pâte de tomate et un peu de bouillon, mélangez et faites mijoter 1 minute à feu doux.",
                            "Épluchez les cornichons si vous le souhaitez, coupez-les en deux, puis en tranches de 2-3 mm d'épaisseur.",
                            "Faites mijoter les cornichons dans une petite quantité de bouillon (à feu très doux sous couvercle, 10 minutes).",
                            "Coupez la viande bouillie, la saucisse, les saucisses, le porc bouilli ou fumé, etc. en fines tranches ou en julienne.",
                            "Mettez les produits à base de viande dans le bouillon prêt avec l'oignon frit, ajoutez les cornichons, une feuille de laurier et faites cuire 5-10 minutes.\n" +
                                    "Ajoutez ensuite les pommes de terre bouillies et mélangez.\n" +
                                    "La soupe Solyanka maison est prête!",
                            "Au moment de servir, ajoutez dans chaque portion de la crème aigre, un peu de persil haché, si vous en avez — un quartier de citron, quelques olives ou câpres.\n" +
                                    "Bon appétit!"
                    },
                    R.raw.solyanka_fr,
                    R.raw.solyanka,
                    new TimerModel[]{
                            new TimerModel(8,10, R.raw.timer1),
                            new TimerModel(4,600,R.raw.timer2),
                    }),
            new RecipeModel("en",
                    "Solyanka",
                    "Russian",
                    "lunch",
                    "potatoes, chicken thighs, sausage, boiled pork, pickled cucumbers, onion, tomato paste, vegetable oil, sour cream, lemon, olives, greens",
                    new String[]{"Prepare the necessary ingredients.",
                            "Cook chicken broth from the meat. To do this, wash the meat, cover with cold water, bring to a boil. Skim off the foam with a slotted spoon. Cook the meat over low heat under a lid for 1 hour. Remove the cooked meat from the broth and let it cool.",
                            "While the chicken is cooking, peel, wash, and slice the potatoes.",
                            "Place the potatoes in a saucepan, cover with water, and cook for 10-15 minutes until tender.",
                            "Drain the water from the cooked potatoes.",
                            "Peel and wash the onion, chop it.",
                            "Heat a frying pan, add vegetable oil. Put the onion in the hot oil.",
                            "Fry the onion over medium heat, stirring, for 1-2 minutes.",
                            "Then add tomato paste and a little broth, mix and simmer for 1 minute over low heat.",
                            "If desired, peel the cucumbers, cut them in half, and slice each into 2-3 mm thick pieces.",
                            "Stew the cucumbers in a small amount of broth (over minimal heat under a lid, 10 minutes).",
                            "Cut boiled meat, sausage, frankfurters, boiled or smoked pork, etc. into thin slices or strips.",
                            "Add the meat products to the prepared broth along with the fried onion, add the cucumbers, bay leaf, and cook for 5-10 minutes.\n" +
                                    "Then add the boiled potatoes and mix.\n" +
                                    "Homemade Solyanka is ready!",
                            "When serving, add sour cream to each portion, some chopped greens, if available — a lemon slice, a few olives or capers.\n" +
                                    "Enjoy your meal!"
                    },
                    R.raw.solyanka_en,
                    R.raw.solyanka,
                    new TimerModel[]{
                            new TimerModel(8,90, R.raw.timer1),
                            new TimerModel(4,600,R.raw.timer2),
                    }),
            new RecipeModel("ru",
                    "Яичница по-бирмингемски",
                    "Английская",
                    "завтрак",
                    "1–2 крупных яйца\n" +
                            "1 кусок белого хлеба (лучше «кирпичик») толщиной 1,5–2 см\n" +
                            "1–2 ст. л. сливочного или топленого масла\n" +
                            "свежемолотый черный или белый перец\n" +
                            "щепотка кайенского перца, по желанию\n" +
                            "соль",
                    new String[]{"Вырезать в куске хлеба «окошко» – квадратик мякиша, оставив бортики толщиной примерно 1 см. «Рамочка» должна быть целой.",
                            "Разогреть в сковороде на среднем огне половину масла, положить «рамочку» и «окошко». Обжарить до румяной корочки. Пока хлеб жарится с одной стороны, аккуратно разбив яйцо в небольшую мисочку, сохранить желток целым.",
                    "Перевернуть оба куска хлеба, добавив на сковороду оставшееся масло (один кусочек обязательно положить внутрь «рамочки»). Влить в «рамочку» яйцо, немного приподнять, чтобы часть белка вытекла наружу – иначе он не прожарится. Жарить, уменьшив огонь, до желаемой консистенции желтка.Едят «бирмингемку» так: окунают «окошко» в желток, а уже потом съедают все остальное."},
                    new TimerModel[]{new TimerModel(1,60,R.raw.timer3)}),
            new RecipeModel("en",
                    "Eggs Birmingham-style",
                    "English",
                    "breakfast",
                    "1–2 large eggs\n" +
                            "1 slice of white bread (preferably 'brick' type) 1.5–2 cm thick\n" +
                            "1–2 tbsp butter or ghee\n" +
                            "freshly ground black or white pepper\n" +
                            "pinch of cayenne pepper, optional\n" +
                            "salt",
                    new String[]{"Cut a 'window' – a square of crumb – out of a slice of bread, leaving borders about 1 cm thick. The 'frame' should remain intact.",
                            "Heat half the butter in a frying pan over medium heat, add the 'frame' and 'window'. Fry until golden crust forms. While the bread fries on one side, carefully crack the egg into a small bowl, keeping the yolk intact.",
                            "Flip both pieces of bread, add the remaining butter to the pan (place one piece inside the 'frame'). Pour the egg into the 'frame', lift slightly so some of the white flows out – otherwise it won't cook through. Fry over reduced heat until the yolk reaches desired consistency. The 'Birmingham' is eaten like this: dip the 'window' into the yolk, then eat everything else."},
                    new TimerModel[]{new TimerModel(1,60,R.raw.timer3)}),
            new RecipeModel("fr",
                    "Œufs à la birmingtonaise",
                    "Anglaise",
                    "petit-déjeuner",
                    "1–2 gros œufs\n" +
                            "1 tranche de pain blanc (de préférence type « brioche ») d'épaisseur 1,5–2 cm\n" +
                            "1–2 c. à s. de beurre ou de ghee\n" +
                            "poivre noir ou blanc fraîchement moulu\n" +
                            "pincée de poivre de Cayenne, facultatif\n" +
                            "sel",
                    new String[]{"Découpez un « cadre » – un carré de mie – dans une tranche de pain, en laissant des bords d'environ 1 cm d'épaisseur. Le « cadre » doit rester intact.",
                            "Faites chauffer la moitié du beurre dans une poêle à feu moyen, ajoutez le « cadre » et le « carreau ». Faites frire jusqu'à obtenir une croûte dorée. Pendant que le pain cuit d'un côté, cassez délicatement l'œuf dans un petit bol, en veillant à garder le jaune intact.",
                            "Retournez les deux morceaux de pain, ajoutez le reste du beurre dans la poêle (placez un morceau à l'intérieur du « cadre »). Versez l'œuf dans le « cadre », soulevez légèrement pour laisser une partie du blanc s'écouler – sinon il ne cuira pas. Faites frire à feu réduit jusqu'à obtenir la consistance désirée du jaune. La « birmingtonaise » se mange ainsi : trempez le « carreau » dans le jaune, puis mangez tout le reste."},
                    new TimerModel[]{new TimerModel(1,60,R.raw.timer3)}),
            new RecipeModel("ru",
                    "Киш с морковью и луком-пореем",
                    "Французская",
                    "ужин",
                            "Мука пшеничная 250 г\n" +
                            "Масло сливочное 40 г\n" +
                            "Яйцо куриное 1 шт.\n" +
                            "Соль по вкусу\n" +
                            "Морковь 400 г\n" +
                            "Лук порей 1 шт.\n" +
                            "Масло растительное рафинированное 2 ст.л.\n" +
                            "Сыр творожный с зеленью 150 г\n" +
                            "Сливки 30% 100 мл\n" +
                            "Яйцо куриное 2 шт.\n" +
                            "Перец чёрный молотый по вкусу\n" +
                            "Соль по вкусу",
                    new String[]{"Муку просейте в большую миску. Хорошо охлажденное, а лучше замороженное сливочное масло нарежьте маленькими кусочками или натрите на крупной терке прямо в миску с мукой, хорошо перемешайте.",
                    "Переложите муку с маслом на рабочую поверхность и порубите смесь в однородную крошку большим ножом с широким лезвием. Вновь сложите мучную смесь в миску, добавьте яйцо.",
                    "Замесите гладкое тесто, при необходимости добавив пару столовых ложек ледяной воды. Заверните тесто в пленку и поместите в холодильник как минимум на 30 минут.",
                            "Пока тесто вылеживается, подготовьте овощи. Вымойте морковь и лук-порей. Морковь очистите. Отрежьте темно-зеленые листья у порея. Нарежьте морковь и светлую часть порея длинными тонкими продольными полосками. Небольшое количество полосок порея и моркови отложите для украшения.",
                            "Разогрейте в большой широкой сковороде растительное масло. Обжарьте в нем основную часть полосок моркови и порея целиком в течение 8–10 минут, аккуратно переворачивая. Приправьте солью и свежемолотым черным перцем.",
                            "Разомните творожный сыр, смешайте со сливками и яйцами, приправьте перцем и солью. Разогрейте духовку до 200 ºС. Застелите пергаментом круглую форму для выпечки диаметром 26 см.",
                            "Достаньте тесто из холодильника и раскатайте его в корж диаметром примерно 32 см — на 6 см больше диаметра формы. Корж получится толщиной около 4 мм. Переложите его в форму, сформировав бортики высотой 3 см. Наколите вилкой в нескольких местах. Запекайте в духовке в течение 15 минут.",
                            "Достаньте форму с коржом из духовки и остудите. Сверху на остывшее тесто выложите ровным слоем обжаренную морковь и порей, залейте сырно-сливочной массой.",
                            "Украсьте верх оставшимися полосками моркови и порея, выкладывая их по спирали. Запекайте киш с морковью и луком-пореем в течение 30 минут, до образования золотистой корочки. Подавайте теплым."
                    }),
            new RecipeModel("en",
                    "Carrot and Leek Quiche",
                    "French",
                    "dinner",
                    "Wheat flour 250 g\n" +
                            "Butter 40 g\n" +
                            "Chicken egg 1 pc.\n" +
                            "Salt to taste\n" +
                            "Carrots 400 g\n" +
                            "Leek 1 pc.\n" +
                            "Refined vegetable oil 2 tbsp.\n" +
                            "Cottage cheese with herbs 150 g\n" +
                            "30% cream 100 ml\n" +
                            "Chicken egg 2 pcs.\n" +
                            "Ground black pepper to taste\n" +
                            "Salt to taste",
                    new String[]{"Sift the flour into a large bowl. Cut very cold, or better yet frozen, butter into small pieces or grate it on a coarse grater directly into the bowl with flour, mix well.",
                            "Transfer the flour and butter mixture to a work surface and chop it into uniform crumbs using a knife with a wide blade. Return the flour mixture to the bowl, add the egg.",
                            "Knead smooth dough, adding a couple tablespoons of ice water if necessary. Wrap the dough in plastic wrap and refrigerate for at least 30 minutes.",
                            "While the dough rests, prepare the vegetables. Wash the carrots and leek. Peel the carrots. Trim the dark green leaves from the leek. Cut the carrots and the light part of the leek into long thin julienne strips. Set aside a small amount of carrot and leek strips for garnish.",
                            "Heat vegetable oil in a large wide skillet. Sauté the main portion of carrot and leek strips whole for 8–10 minutes, carefully turning them. Season with salt and freshly ground black pepper.",
                            "Mash the cottage cheese, mix with cream and eggs, season with pepper and salt. Preheat the oven to 200 ºC. Line a 26 cm round baking dish with parchment paper.",
                            "Take the dough out of the refrigerator and roll it into a disk about 32 cm in diameter — 6 cm larger than the dish. The disk should be about 4 mm thick. Transfer it to the dish, forming 3 cm high sides. Prick with a fork in several places. Bake in the oven for 15 minutes.",
                            "Remove the dish with the crust from the oven and let it cool. Spread the fried carrots and leeks evenly over the cooled crust, pour the cheese-cream mixture over them.",
                            "Garnish the top with the remaining carrot and leek strips arranged in a spiral. Bake the carrot and leek quiche for 30 minutes until golden crust forms. Serve warm."
                    }),
            new RecipeModel("fr",
                    "Quiche aux carottes et poireaux",
                    "Française",
                    "dîner",
                    "Farine de blé 250 g\n" +
                            "Beurre 40 g\n" +
                            "Œuf de poule 1 pièce\n" +
                            "Sel au goût\n" +
                            "Carottes 400 g\n" +
                            "Poireau 1 pièce\n" +
                            "Huile végétale raffinée 2 c. à s.\n" +
                            "Fromage frais aux herbes 150 g\n" +
                            "Crème 30% 100 ml\n" +
                            "Œufs de poule 2 pièces\n" +
                            "Poivre noir moulu au goût\n" +
                            "Sel au goût",
                    new String[]{"Tamisez la farine dans un grand bol. Coupez le beurre très froid, ou mieux encore congelé, en petits morceaux ou râpez-le directement dans le bol avec la farine à l'aide d'une râpe à gros trous, mélangez bien.",
                            "Transférez le mélange farine-beurre sur le plan de travail et hachez-le en miettes homogènes avec un grand couteau à large lame. Remettez le mélange de farine dans le bol, ajoutez l'œuf.",
                            "Pétrissez une pâte lisse, en ajoutant si nécessaire un couple de cuillères à soupe d'eau glacée. Enveloppez la pâte dans du film plastique et placez-la au réfrigérateur pendant au moins 30 minutes.",
                            "Pendant que la pâte repose, préparez les légumes. Lavez les carottes et le poireau. Épluchez les carottes. Coupez les feuilles vert foncé du poireau. Coupez les carottes et la partie claire du poireau en longues lanières fines. Réservez une petite quantité de lanières de carottes et de poireaux pour la décoration.",
                            "Faites chauffer l'huile végétale dans une grande poêle large. Faites revenir la majeure partie des lanières de carottes et de poireaux entières pendant 8 à 10 minutes, en les retournant délicatement. Assaisonnez de sel et de poivre noir fraîchement moulu.",
                            "Écrasez le fromage frais, mélangez-le avec la crème et les œufs, assaisonnez de poivre et de sel. Préchauffez le four à 200 ºC. Tapissez une forme ronde de 26 cm de diamètre de papier sulfurisé.",
                            "Sortez la pâte du réfrigérateur et étirez-la en un disque d'environ 32 cm de diamètre — 6 cm plus grand que la forme. Le disque aura une épaisseur d'environ 4 mm. Transférez-le dans la forme, formez des bords de 3 cm de hauteur. Piquez à la fourchette en plusieurs endroits. Faites cuire au four pendant 15 minutes.",
                            "Sortez la forme avec la pâte du four et laissez refroidir. Étalez uniformément les carottes et poireaux frits sur la pâte refroidie, versez la masse fromage-crème par-dessus.",
                            "Décorez le dessus avec les lanières restantes de carottes et de poireaux disposées en spirale. Faites cuire la quiche aux carottes et poireaux pendant 30 minutes, jusqu'à formation d'une croûte dorée. Servez tiède."
                    })
    );

    public List<RecipeModel> getRecipes(String locale, @Nullable String cuisine, @Nullable String type){
        Stream<RecipeModel> results=modelList.stream().filter(recipeModel -> Objects.equals(recipeModel.recipeLocale,locale));

        if (cuisine!=null)
            results=results.filter(recipeModel -> Objects.equals(recipeModel.recipeCuisine,cuisine));

        if (type!=null)
            results=results.filter(recipeModel -> Objects.equals(recipeModel.recipeType,type));

        return results.collect(Collectors.toList());
    }
}
