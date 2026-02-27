package org.skypro.skyshop.exception;

import org.skypro.skyshop.article.Searchable;

import java.util.Comparator;

public class MyComparator implements Comparator<Searchable> {

    // Реализация Comparator для SearchEngine.
    @Override
    public int compare(Searchable s1, Searchable s2) {
        if (Integer.compare(s2.searchTerm().length(), s1.searchTerm().length()) == 0) {
            return s1.searchTerm().compareTo(s2.searchTerm());
        }
        return Integer.compare(s2.searchTerm().length(), s1.searchTerm().length());
    }
}
