package org.example.inline;

import org.example.Element;

import java.util.Objects;

/**
 * Класс для создания ссылок Markdown.
 */
public class Link extends Element {
    private final String text;
    private final String url;

    /**
     * Создаёт ссылку.
     *
     * @param text отображаемый текст ссылки
     * @param url адрес ссылки
     */
    public Link(String text, String url) {
        if (text == null || url == null) {
            throw new IllegalArgumentException("Содержимое ссылки не должно быть null");
        }

        this.text = text;
        this.url = url;
    }

    /**
     * Возвращает текст ссылки.
     *
     * @return текст ссылки
     */
    public String getText() {
        return text;
    }

    /**
     * Возвращает адрес ссылки.
     *
     * @return адрес ссылки
     */
    public String getUrl() {
        return url;
    }

    /**
     * Преобразует ссылку в строку Markdown.
     *
     * @return строковое представление ссылки
     */
    @Override
    public String toString() {
        return "[" + text + "]" + "(" + url + ")";
    }

    /**
     * Проверяет равенство ссылок.
     *
     * @param obj объект для сравнения
     * @return true, если объекты равны
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null) {
            return false;
        }

        if (this.getClass() != obj.getClass()) {
            return false;
        }

        Link objLink = (Link) obj;
        return text.equals(objLink.text) && url.equals(objLink.url);
    }

    /**
     * Возвращает хеш-код ссылки.
     *
     * @return хеш-код ссылки
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), text, url);
    }
}
