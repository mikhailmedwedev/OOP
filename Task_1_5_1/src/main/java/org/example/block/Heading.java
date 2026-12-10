package org.example.block;

import org.example.Element;

import java.util.Objects;

public class Heading extends Element {
    private final int level;
    private final String content;

    public Heading(int level, String content) {
        if (level < 1 || level > 6) {
            throw new IllegalArgumentException("Некорректный уровень заголовка");
        }
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не может быть null");
        }

        this.level = level;
        this.content = content;
    }

    public int getLevel() {
        return level;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return "#".repeat(level) + " " + content;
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

        Heading objHeading = (Heading) obj;
        return level == objHeading.level && content.equals(objHeading.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), level, content);
    }
}
