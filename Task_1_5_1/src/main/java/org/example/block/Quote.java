package org.example.block;

import java.util.Objects;

import org.example.Element;

/**
 * Класс для создания цитат Markdown.
 */
public class Quote extends Element {
    private final String content;

    /**
     * Создаёт цитату.
     *
     * @param content содержимое цитаты
     */
    public Quote(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }

        this.content = content;
    }

    /**
     * Возвращает содержимое цитаты.
     *
     * @return содержимое цитаты
     */
    public String getContent() {
        return content;
    }

    /**
     * Преобразует цитату в строку Markdown.
     *
     * @return строковое представление цитаты
     */
    @Override
    public String toString() {
        return "> " + content.replace("\n", "\n> ");
    }

    /**
     * Проверяет равенство цитат.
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

        Quote objQuote = (Quote) obj;
        return content.equals(objQuote.content);
    }

    /**
     * Возвращает хеш-код цитаты.
     *
     * @return хеш-код цитаты
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

}
