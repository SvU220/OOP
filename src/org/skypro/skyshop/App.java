package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;

import java.util.List;
import java.util.Map;

public class App {
    public static void main(String[] args) throws BestResultNotFound {

        try {
            eXp();
        } catch (IllegalArgumentException e) {
            System.out.println("Проверка цены: " + e.getMessage());
        }

        System.out.println();

        ProductBasket productBasket = new ProductBasket();

        Product product0 = new SimpleProduct("ручка", 100);
        Product product1 = new DiscountedProduct("календарь", 200, 20);
        Product product2 = new FixPriceProduct("блокнот");
        Product product3 = new SimpleProduct("степлер", 400);
        Product product4 = new SimpleProduct("ежедневник", 500);

        //добавление продукта в корзину

        productBasket.productAdd(product0);
        productBasket.productAdd(product1);
        productBasket.productAdd(product2);
        productBasket.productAdd(product3);
        productBasket.productAdd(product4);
        productBasket.productAdd(new SimpleProduct("степлер", 350));

        System.out.println("печать корзины и получение общей стоимости, результат:");
        productBasket.printBasket();

        System.out.println();
        System.out.println("поиск товара в корзине по названию, если товар есть в корзине, результат:");
        String targetTitle = "степлер";
        System.out.println(productBasket.findProduct(targetTitle));

        System.out.println();
        System.out.println("поиск по названию товара, отсутствующего в корзине, результат:");
        String targetTitle1 = "карандаш";
        System.out.println(productBasket.findProduct(targetTitle1));

        System.out.println();
        System.out.println("Удалённые товары:");
        List<Product> removed = productBasket.removeProductsByName("степлер");
        for (Product product : removed) {
            System.out.println(product);
        }
        System.out.println("\nКорзина после удаления степлеров:");
        productBasket.printBasket();

        System.out.println("\nУдаление товара «карандаш»:");
        List<Product> missing = productBasket.removeProductsByName("карандаш");
        if (missing.isEmpty()) {
            System.out.println("Список пуст");
        }
        System.out.println("Содержимое корзины:");
        productBasket.printBasket();

        System.out.println();
        System.out.println("очистка и печать пустой корзины, результат:");
        productBasket.clearBasket();
        productBasket.printBasket();

        System.out.println();
        System.out.println("поиск товара в пустой корзине, результат:");
        String targetTitle2 = "степлер";
        System.out.println(productBasket.findProduct(targetTitle2));

        SearchEngine checkElements = new SearchEngine();

        Article article0 = new Article("отзыв на степлер", "отличный");
        Article article1 = new Article("отзыв на блокнот", "хороший");


        checkElements.add(article0);
        checkElements.add(article1);
        checkElements.add(product3);
        checkElements.add(product1);
        checkElements.add(product2);
        checkElements.add(product0);
        checkElements.add(product4);
        checkElements.add(new Article("обзор блокнотов", "Сравнение обложек"));
        checkElements.add(new Article("обзор ручек", "Сравнение цветов"));
        checkElements.add(new Article("обзор календарей", "Настольные модели"));

        System.out.println();
        System.out.println("поиск товара и статей по названию, результат:");
        for (String term : List.of("степлер", "блокнот", "календарь", "о")) {
            Map<String, Searchable> results = checkElements.search(term);
            System.out.println("\nЗапрос «" + term + "». Найдено: " + results.size());
            for (Searchable result : results.values()) {
                System.out.println(result);
            }
        }

        try {
            System.out.println();
            System.out.println("поиск самого подходящего элемента");
            checkElements.searchable("календарь");
        } catch (BestResultNotFound e) {
            e.printStackTrace();
        }

    }

    private static void eXp() {
        Product productInvalid0 = new SimpleProduct("ручка", 0);
        Product productInvalid1 = new DiscountedProduct("календарь", 0, 20);
        Product productInvalid2 = new DiscountedProduct("календарь", 100, 200);
    }
}
