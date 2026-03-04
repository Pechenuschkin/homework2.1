package org.skypro.skyshop.basket;

import org.skypro.skyshop.article.Searchable;
import org.skypro.skyshop.exception.BestResultNotFound;
import org.skypro.skyshop.exception.MyComparator;

import java.util.*;
import java.util.stream.Collectors;

public class SearchEngine {

    // Изменили список на множество.
    // Изменили массив на список.
    // Объявляем поля класса.
    private final Set<Searchable> searchableItems;

    //  Создаём конструктор.
    public SearchEngine() {
        this.searchableItems = new HashSet<>();
    }

    // Добавляем новый объект в список поискового движка.
    public void add(Searchable item) {
        if (item != null) {
            searchableItems.add(item);
        }
    }

    // Заменили цикл на stream.
    // Изменили список на Set.
    // Изменили список на мапу.
    // Изменили массив на список.
    // Поиск по массиву Searchable.
    public Set<Searchable> search(String name) {
        return searchableItems.stream()
                .filter(s -> s != null && s.searchTerm().contains(name))
                .collect(Collectors.toCollection(() -> new TreeSet<>(new MyComparator())));
    }


    // Метод поиска самого подходящего элемента.
    public Searchable searchable(String search) throws BestResultNotFound {
        Searchable searchable = null;
        int maxQuantity = 0;
        for (Searchable s : searchableItems) {
            if (s != null) {
                int quantity = 0;
                int index = 0;
                int indexStrings = s.searchTerm().indexOf(search, index);
                while (indexStrings != -1) {
                    quantity++;
                    index = indexStrings + search.length();
                    indexStrings = s.searchTerm().indexOf(search, index);
                }
                if (quantity > maxQuantity) {
                    maxQuantity = quantity;
                    searchable = s;
                }
            }
        }
        if (maxQuantity == 0) {
            throw new BestResultNotFound("Элемента не нашлось!");
        }
        return searchable;
    }

}