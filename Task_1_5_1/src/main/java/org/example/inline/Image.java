package org.example.inline;

public class Image extends Link {
    public Image(String text, String url) {
        super(text, url);
    }

    @Override
    public String toString() {
        return "!" + super.toString();
    }
}