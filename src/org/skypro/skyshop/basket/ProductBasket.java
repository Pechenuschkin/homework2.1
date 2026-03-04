package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;
import java.util.stream.Stream;

public class ProductBasket {

    // Изменили список на мапу.
    // Изменили массив на список.
    // Создаём корзину для товаров.
    private Map<String, List<Product>> products = new HashMap<>();


    // Добавляем продукты в корзину.
    public void addProduct(Product product) {
        if (product != null) {
            products.computeIfAbsent(product.getStationery(), k -> new ArrayList<>()).add(product);
        } else {
            System.out.println("Нельзя добавить null");
        }
    }


    // Расчёт стоимости корзины. Заменили цикл на поток.
    public void basketCostCalculation() {
        int totalСost = products.values()
                .stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getCost)
                .sum();
        System.out.println("Стоимость корзины" + " " + totalСost);
    }


    // Печатаем содержимое корзины. Заменили цикл на поток.
    public void printingContentsBasket() {
        products.values()
                .stream()
                .flatMap(Collection::stream)
                .filter(p -> p != null)
                .forEach(p -> System.out.println(p));
        basketCostCalculation();
        System.out.println("Специальных товаров:" + getSpecialCount());
    }

    // Метод для подсчёта специальных продуктов.
    private long getSpecialCount() {
        return products.values()
                .stream()
                .flatMap(Collection::stream)
                .filter(p -> p.isSpecial())
                .count();
    }

    // Проверяем наличие продукта в корзине.
    public boolean checkingForAvailability(String product) {
        for (String p : products.keySet()) {
            if (p == null) {
                break;
            } else if (p.equals(product)) {
                return true;
            }
        }
        return false;
    }

    //  Очистка корзины.
    public void clearingArray() {
        products.clear();
    }

    //Удаление продукта по имени из корзины
    public void deletedByName(String name) {
        Iterator<Map.Entry<String, List<Product>>> iterator = products.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, List<Product>> element = iterator.next();
            if (name == element.getKey()) {
                iterator.remove();
            }
        }
    }


}

