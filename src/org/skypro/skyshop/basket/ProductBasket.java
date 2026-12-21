package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {
    private final List<Product> basket = new LinkedList<>();

    public void productAdd(Product addProduct) {
        basket.add(addProduct);
    }

    public int totalCost() {
        int sum = 0;
        for (Product product : basket) {
            sum += product.getPrice();
        }
        return sum;
    }

    public void printBasket() {
        if (basket.isEmpty()) {
            System.out.println("в корзине пусто");
        }
        int countSpecial = 0;
        for (Product product : basket) {
            System.out.println(product);
            if (product.isSpecial()) {
                countSpecial++;
            }
        }
        System.out.println("ИТОГО: " + totalCost());
        System.out.println("Специальных товаров: " + countSpecial);
    }

    public boolean findProduct(String targetTitle) {
        for (Product product : basket) {
            if (product.getTitle().equals(targetTitle)) {
                return true;
            }
        }
        return false;
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removed = new LinkedList<>();
        Iterator<Product> iterator = basket.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getTitle().equals(name)) {
                removed.add(product);
                iterator.remove();
            }
        }
        return removed;
    }

    public void clearBasket() {
        basket.clear();
    }
}
