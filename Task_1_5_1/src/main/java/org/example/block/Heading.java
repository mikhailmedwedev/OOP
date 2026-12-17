package org.example.block;

import java.util.Objects;

import org.example.Element;

/**
 * Класс для создания заголовков Markdown.
 */
public class Heading extends Element {
    private final int level;
    private final String content;

    /**
     * Создаёт заголовок заданного уровня.
     *
     * @param level уровень заголовка от 1 до 6
     * @param content содержимое заголовка
     */
    public Heading(int level, String content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Некорректный уровень заголовка");
        }
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }

        this.level = level;
        this.content = content;
    }

    /**
     * Возвращает уровень заголовка.
     *
     * @return уровень заголовка
     */
    public int getLevel() {
        return level;
    }

    /**
     * Возвращает содержимое заголовка.
     *
     * @return содержимое заголовка
     */
    public String getContent() {
        return content;
    }

    /**
     * Преобразует заголовок в строку Markdown.
     *
     * @return строковое представление заголовка
     */
    @Override
    public String toString() {
        return "#".repeat(level) + " " + content;
    }

    /**
     * Проверяет равенство заголовков.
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

        Heading objHeading = (Heading) obj;
        return level == objHeading.level && content.equals(objHeading.content);
    }

    /**
     * Возвращает хеш-код заголовка.
     *
     * @return хеш-код заголовка
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), level, content);
    }
}
