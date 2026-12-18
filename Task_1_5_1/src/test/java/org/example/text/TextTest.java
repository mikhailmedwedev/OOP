package org.example.text;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class TextTest {

    @Test
    void shouldCreateText() {
        Text text = new Text("Hello");

        assertEquals("Hello", text.toString());
        assertEquals("Hello", text.getContent());
    }

    @Test
    void shouldFormatText() {
        assertEquals("**Hello**", new Text.Bold("Hello").toString());
        assertEquals("*Hello*", new Text.Italic("Hello").toString());
        assertEquals("~~Hello~~", new Text.Strikethrough("Hello").toString());
        assertEquals("`Hello`", new Text.Code("Hello").toString());
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(IllegalArgumentException.class, () -> new Text(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Bold(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Italic(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Strikethrough(null));
        assertThrows(IllegalArgumentException.class, () -> new Text.Code(null));
    }

    @Test
    void shouldBeEqualWhenContentIsTheSame() {
        Text first = new Text("Hello");
        Text second = new Text("Hello");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Text first = new Text("Hello");
        Text second = new Text("World");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualWhenTypesAreDifferent() {
        assertNotEquals(new Text("Hello"), new Text.Bold("Hello"));
        assertNotEquals(new Text.Bold("Hello"), new Text.Italic("Hello"));
        assertNotEquals(new Text.Italic("Hello"), new Text.Code("Hello"));
    }

    @Test
    void shouldBeEqualToItself() {
        Text text = new Text("Hello");

        assertEquals(text, text);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Text text = new Text("Hello");

        assertNotEquals(null, text);
        assertNotEquals("Hello", text);
    }

    @Test
    void shouldSupportEmptyContent() {
        Text text = new Text("");

        assertEquals("", text.toString());
        assertEquals("", text.getContent());
    }
}