package org.example.inline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class LinkTest {

    @Test
    void shouldCreateLink() {
        Link link = new Link("Google", "https://google.com");

        assertEquals("Google", link.getText());
        assertEquals("https://google.com", link.getUrl());
        assertEquals("[Google](https://google.com)", link.toString());
    }

    @Test
    void shouldThrowExceptionWhenTextIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Link(null, "https://google.com")
        );
    }

    @Test
    void shouldThrowExceptionWhenUrlIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Link("Google", null)
        );
    }

    @Test
    void shouldThrowExceptionWhenBothArgumentsAreNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Link(null, null)
        );
    }

    @Test
    void shouldSupportEmptyTextAndUrl() {
        Link link = new Link("", "");

        assertEquals("", link.getText());
        assertEquals("", link.getUrl());
        assertEquals("[]()", link.toString());
    }

    @Test
    void shouldBeEqualWhenTextAndUrlAreTheSame() {
        Link first = new Link("Google", "https://google.com");
        Link second = new Link("Google", "https://google.com");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenTextsAreDifferent() {
        Link first = new Link("Google", "https://google.com");
        Link second = new Link("Yandex", "https://google.com");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualWhenUrlsAreDifferent() {
        Link first = new Link("Google", "https://google.com");
        Link second = new Link("Google", "https://yandex.ru");

        assertNotEquals(first, second);
    }

    @Test
    void shouldBeEqualToItself() {
        Link link = new Link("Google", "https://google.com");

        assertEquals(link, link);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Link link = new Link("Google", "https://google.com");

        assertNotEquals(null, link);
        assertNotEquals("Google", link);
    }
}
