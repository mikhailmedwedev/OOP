package org.example.block;

import org.example.Element;

import java.util.Objects;

public class Quote extends Element {
    private final String content;

    public Quote(String content) {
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
        return "> " + content.replace("\n", "\n> ");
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

        Quote objQuote = (Quote) obj;
        return content.equals(objQuote.content);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content);
    }

}
