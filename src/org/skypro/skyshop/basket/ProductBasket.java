package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {

    // Изменили список на мапу.
    // Изменили массив на список.
    // Создаём корзину для товаров.
    public Map<String, List<Product>> products = new HashMap<>();


    // Добавляем продукты в корзину.
    public void addProduct(Product product) {
        if (product != null) {
            products.computeIfAbsent(product.getStationery(), k -> new ArrayList<>()).add(product);
        } else {
            System.out.println("Нельзя добавить null");
        }
    }

    // Расчёт стоимости корзины.
    public void basketCostCalculation() {
        int totalСost = 0;
        for (List<Product> list : products.values()) {
            for (Product p : list) {
                if (p != null) {
                    totalСost += p.getCost();
                }
            }
        }
        System.out.println("Стоимость корзины" + " " + totalСost);
    }

    // Печатаем содержимое корзины.
    public void printingContentsBasket() {
        for (List<Product> list : products.values()) {
            for (Product p : list) {
                if (p != null) {
                    System.out.println(p);
                }
            }
        }
        basketCostCalculation();
        int count = 0;
        for (List<Product> list : products.values()) {
            for (Product p : list) {
                if (p == null) {
                    break;
                } else if (p.isSpecial()) {
                    count++;
                }
            }
        }
        System.out.println("Специальных товаров:" + count);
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

