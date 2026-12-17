package org.example.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ImageTest {

    @Test
    void shouldCreateImage() {
        Image image = new Image("Cat", "https://example.com/cat.png");

        assertEquals("Cat", image.getText());
        assertEquals("https://example.com/cat.png", image.getUrl());
        assertEquals("![Cat](https://example.com/cat.png)", image.toString());
    }

    @Test
    void shouldBeInstanceOfLink() {
        Image image = new Image("Cat", "https://example.com/cat.png");

        assertInstanceOf(Link.class, image);
    }

    @Test
    void shouldThrowExceptionWhenTextIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Image(null, "https://example.com/cat.png")
        );
    }

    @Test
    void shouldThrowExceptionWhenUrlIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Image("Cat", null)
        );
    }

    @Test
    void shouldSupportEmptyTextAndUrl() {
        Image image = new Image("", "");

        assertEquals("![]()", image.toString());
    }
}
