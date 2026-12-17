package org.example.block;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class HeadingTest {

    @Test
    void shouldCreateHeading() {
        Heading heading = new Heading(1, "Hello");

        assertEquals(1, heading.getLevel());
        assertEquals("Hello", heading.getContent());
        assertEquals("# Hello", heading.toString());
    }

    @Test
    void shouldFormatHeadingsWithDifferentLevels() {
        assertEquals("# Title", new Heading(1, "Title").toString());
        assertEquals("## Title", new Heading(2, "Title").toString());
        assertEquals("### Title", new Heading(3, "Title").toString());
        assertEquals("#### Title", new Heading(4, "Title").toString());
        assertEquals("##### Title", new Heading(5, "Title").toString());
        assertEquals("###### Title", new Heading(6, "Title").toString());
    }

    @Test
    void shouldThrowExceptionWhenLevelIsInvalid() {
        assertThrows(IllegalArgumentException.class,
                () -> new Heading(0, "Title"));

        assertThrows(IllegalArgumentException.class,
                () -> new Heading(7, "Title"));

        assertThrows(IllegalArgumentException.class,
                () -> new Heading(-1, "Title"));
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> new Heading(1, null));
    }

    @Test
    void shouldSupportEmptyContent() {
        Heading heading = new Heading(1, "");

        assertEquals("# ", heading.toString());
        assertEquals("", heading.getContent());
    }

    @Test
    void shouldBeEqualWhenLevelAndContentAreTheSame() {
        Heading first = new Heading(2, "Title");
        Heading second = new Heading(2, "Title");

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenLevelsAreDifferent() {
        Heading first = new Heading(1, "Title");
        Heading second = new Heading(2, "Title");

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualWhenContentsAreDifferent() {
        Heading first = new Heading(1, "Title");
        Heading second = new Heading(1, "Other");

        assertNotEquals(first, second);
    }

    @Test
    void shouldBeEqualToItself() {
        Heading heading = new Heading(1, "Title");

        assertEquals(heading, heading);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Heading heading = new Heading(1, "Title");

        assertNotEquals(null, heading);
        assertNotEquals("Title", heading);
    }
}
