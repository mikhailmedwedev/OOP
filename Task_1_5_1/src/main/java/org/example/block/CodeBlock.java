package org.example.block;

import org.example.Element;

import java.util.Objects;

public class CodeBlock extends Element {
    private final String content;
    private final String language;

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

    public CodeBlock(String content) {
        this(content, "");
    }

    public String getContent() {
        return content;
    }

    public String getLanguage() {
        return language;
    }

    @Override
    public String toString() {
        String border = getBorder();

        String separator = "";
        if (!content.isEmpty() && !content.endsWith("\n")
                && !content.endsWith("\r")) {
            separator = "\n";
        }

        return border + language + "\n"
                + content + separator + border;
    }

    private String getBorder() {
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

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content, language);
    }
}
