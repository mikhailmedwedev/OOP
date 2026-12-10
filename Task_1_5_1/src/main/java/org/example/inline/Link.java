package org.example.inline;

import org.example.Element;

import java.util.Objects;

public class Link extends Element {
    private final String text;
    private final String url;

    public Link(String text, String url) {
        if (text == null || url == null) {
            throw new IllegalArgumentException("Содержимое ссылки не должно быть null");
        }

        this.text = text;
        this.url = url;
    }

    public String getText() {
        return text;
    }

    public String getUrl() {
        return url;
    }

    @Override
    public String toString() {
        return "[" + text + "]" + "(" + url + ")";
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

        Link objLink = (Link) obj;
        return text.equals(objLink.text) && url.equals(objLink.url);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), text, url);
    }
}
