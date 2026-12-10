package org.example.text;

import org.example.Element;

import java.util.Objects;

public class Text extends Element {
    private final String content;

    public Text(String content) {
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }

        this.content = content;
    }

    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        return content;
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

        Text objText = (Text) obj;
        return content.equals(objText.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

    public static class Bold extends Text {
        public Bold(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "**" + getContent() + "**";
        }
    }

    public static class Italic extends Text {
        public Italic(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "*" + getContent() + "*";
        }
    }

    public static class Strikethrough extends Text {
        public Strikethrough(String content) {
            super(content);
        }

        @Override
        public String toString() {
            return "~~" + getContent() + "~~";
        }
    }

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
