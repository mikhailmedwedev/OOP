package org.example.block;

import java.util.Objects;

import org.example.Element;

/**
 * Класс для создания блоков кода Markdown.
 */
public class CodeBlock extends Element {
    private final String content;
    private final String language;

    /**
     * Создаёт блок кода с указанным языком программирования.
     *
     * @param content содержимое блока кода
     * @param language язык программирования
     */
    public CodeBlock(String content, String language) {
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }
        if (language == null) {
            throw new IllegalArgumentException("Язык не должен быть null");
        }
        if (language.contains("\n") || language.contains("\r")
                || language.contains("`")) {
            throw new IllegalArgumentException("Некорректное название языка");
        }

        this.content = content;
        this.language = language;
    }

    /**
     * Создаёт блок кода без указания языка программирования.
     *
     * @param content содержимое блока кода
     */
    public CodeBlock(String content) {
        this(content, "");
    }

    /**
     * Возвращает содержимое блока кода.
     *
     * @return содержимое блока кода
     */
    public String getContent() {
        return content;
    }

    /**
     * Возвращает язык программирования.
     *
     * @return язык программирования
     */
    public String getLanguage() {
        return language;
    }

    /**
     * Преобразует блок кода в строку Markdown.
     *
     * @return строковое представление блока кода
     */
    @Override
    public String toString() {
        String border = findBorder();

        String separator = "";
        if (!content.isEmpty() && !content.endsWith("\n")
                && !content.endsWith("\r")) {
            separator = "\n";
        }

        return border + language + "\n"
                + content + separator + border;
    }

    /**
     * Определяет длину ограничителя блока кода.
     *
     * @return строка из обратных кавычек, используемая в качестве ограничителя
     */
    private String findBorder() {
        int maxCount = 0;
        int currentCount = 0;

        for (int i = 0; i < content.length(); i++) {
            if (content.charAt(i) == '`') {
                currentCount++;
                maxCount = Math.max(maxCount, currentCount);
            } else {
                currentCount = 0;
            }
        }

        return "`".repeat(Math.max(3, maxCount + 1));
    }

    /**
     * Проверяет равенство блоков кода.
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

        CodeBlock objCodeBlock = (CodeBlock) obj;
        return content.equals(objCodeBlock.content)
                && language.equals(objCodeBlock.language);
    }

    /**
     * Возвращает хеш-код блока кода.
     *
     * @return хеш-код блока кода
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content, language);
    }
}
