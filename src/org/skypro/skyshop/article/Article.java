package org.skypro.skyshop.article;

import java.util.Objects;

/**
 * @param articleTitle Создаём поля класса.
 */
public record Article(String articleTitle, String textArticle) implements Searchable {

    // Создаём конструктор.

    // Переопределяем метод toString.
    @Override
    public String toString() {
        return articleTitle() + ":" + "\n" + textArticle();
    }

    // Переопределяем метод searchTerm
    @Override
    public String searchTerm() {
        return articleTitle;
    }

    // Переопределяем метод getOfTypeContent
    @Override
    public String getOfTypeContent() {
        return "ARTICLE";
    }

    // Переопределяем метод getOfNameObject
    @Override
    public String getOfNameObject() {
        return articleTitle;
    }

    // Переопределение equals.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article articleTitle = (Article) o;
        return Objects.equals(articleTitle, articleTitle.articleTitle);
    }

    // Переопределение hashCode.
    @Override
    public int hashCode() {
        return Objects.hash(articleTitle);
    }
}
