package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductBasket {
    private final Map<String, List<Product>> basket = new LinkedHashMap<>();

    public void productAdd(Product addProduct) {
        basket.computeIfAbsent(addProduct.getTitle(), title -> new ArrayList<>()).add(addProduct);
    }

    public int totalCost() {
        int sum = 0;
        for (List<Product> products : basket.values()) {
            for (Product product : products) {
                sum += product.getPrice();
            }
        }
        return sum;
    }

    public void printBasket() {
        if (basket.isEmpty()) {
            System.out.println("в корзине пусто");
        }
        int countSpecial = 0;
        for (List<Product> products : basket.values()) {
            for (Product product : products) {
                System.out.println(product);
                if (product.isSpecial()) {
                    countSpecial++;
                }
            }
        }
        System.out.println("ИТОГО: " + totalCost());
        System.out.println("Специальных товаров: " + countSpecial);
    }

    public boolean findProduct(String targetTitle) {
        return basket.containsKey(targetTitle);
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removed = basket.remove(name);
        if (removed == null) {
            return new ArrayList<>();
        }
        return removed;
    }

    public void clearBasket() {
        basket.clear();
    }
}
