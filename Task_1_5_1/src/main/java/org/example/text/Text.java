package org.example.text;

import org.example.Element;

import java.util.Objects;

/**
 * Класс обычного текста с поддержкой форматирования Markdown.
 */
public class Text extends Element {
    private final String content;

    /**
     * Создаёт текстовый элемент.
     *
     * @param content содержимое текста
     */
    public Text(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }

        this.content = content;
    }

    /**
     * Возвращает содержимое текста.
     *
     * @return содержимое текста
     */
    public String getContent() {
        return content;
    }

    /**
     * Возвращает текст без форматирования.
     *
     * @return содержимое текста
     */
    @Override
    public String toString() {
        return content;
    }

    /**
     * Проверяет равенство текстовых элементов.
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

        Text objText = (Text) obj;
        return content.equals(objText.content);
    }

    /**
     * Возвращает хеш-код текстового элемента.
     *
     * @return хеш-код элемента
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

    /**
     * Представляет текст жирным шрифтом.
     */
    public static class Bold extends Text {
        public Bold(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "**" + getContent() + "**";
        }
    }

    /**
     * Представляет текст курсивом.
     */
    public static class Italic extends Text {
        public Italic(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "*" + getContent() + "*";
        }
    }

    /**
     * Представляет зачёркнутый текст.
     */
    public static class Strikethrough extends Text {
        public Strikethrough(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "~~" + getContent() + "~~";
        }
    }

    /**
     * Представляет однострочный блок кода.
     */
    public static class Code extends Text {
        public Code(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "`" + getContent() + "`";
        }
    }

}
