package org.example.list;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.example.Element;
import org.example.text.Text;
import org.junit.jupiter.api.Test;

class MarkdownListTest {

    @Test
    void shouldCreateUnorderedList() {
        MarkdownList list = new MarkdownList(
                List.of(new Text("Apple"), new Text("Banana")),
                false
        );

        assertEquals("- Apple\n- Banana", list.toString());
        assertFalse(list.isOrdered());
    }

    @Test
    void shouldCreateOrderedList() {
        MarkdownList list = new MarkdownList(
                List.of(new Text("Apple"), new Text("Banana")),
                true
        );

        assertEquals("1. Apple\n2. Banana", list.toString());
        assertTrue(list.isOrdered());
    }

    @Test
    void shouldReturnItems() {
        List<Element> items = List.of(
                new Text("Apple"),
                new Text("Banana")
        );

        MarkdownList list = new MarkdownList(items, false);

        assertEquals(items, list.getItems());
    }

    @Test
    void shouldCreateEmptyList() {
        MarkdownList list = new MarkdownList(List.of(), false);

        assertEquals("", list.toString());
        assertTrue(list.getItems().isEmpty());
    }

    @Test
    void shouldFormatElementsWithMarkdownFormatting() {
        MarkdownList list = new MarkdownList(
                List.of(
                        new Text.Bold("Important"),
                        new Text.Italic("Note")
                ),
                false
        );

        assertEquals("- **Important**\n- *Note*", list.toString());
    }

    @Test
    void shouldIndentMultilineItems() {
        MarkdownList list = new MarkdownList(
                List.of(new Text("First\nSecond")),
                false
        );

        assertEquals("- First\n  Second", list.toString());
    }

    @Test
    void shouldIndentMultilineItemsInOrderedList() {
        MarkdownList list = new MarkdownList(
                List.of(new Text("First\nSecond")),
                true
        );

        assertEquals("1. First\n   Second", list.toString());
    }

    @Test
    void shouldBeEqualWhenContentsAndOrderAreTheSame() {
        MarkdownList first = new MarkdownList(
                List.of(new Text("Apple"), new Text("Banana")),
                false
        );

        MarkdownList second = new MarkdownList(
                List.of(new Text("Apple"), new Text("Banana")),
                false
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenOrderTypeIsDifferent() {
        MarkdownList unordered = new MarkdownList(
                List.of(new Text("Apple")),
                false
        );

        MarkdownList ordered = new MarkdownList(
                List.of(new Text("Apple")),
                true
        );

        assertNotEquals(unordered, ordered);
    }

    @Test
    void shouldNotBeEqualWhenItemsAreDifferent() {
        MarkdownList first = new MarkdownList(
                List.of(new Text("Apple")),
                false
        );

        MarkdownList second = new MarkdownList(
                List.of(new Text("Banana")),
                false
        );

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        MarkdownList list = new MarkdownList(List.of(new Text("Apple")), false);

        assertNotEquals(null, list);
        assertNotEquals("Apple", list);
    }

    @Test
    void shouldBeEqualToItself() {
        MarkdownList list = new MarkdownList(List.of(new Text("Apple")), false);

        assertEquals(list, list);
    }

    @Test
    void shouldThrowExceptionWhenItemsAreNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new MarkdownList(null, false)
        );
    }

    @Test
    void shouldThrowExceptionWhenItemIsNull() {
        List<Element> items = new ArrayList<>();
        items.add(new Text("Apple"));
        items.add(null);

        assertThrows(
                IllegalArgumentException.class,
                () -> new MarkdownList(items, false)
        );
    }

    @Test
    void shouldNotChangeWhenOriginalListIsModified() {
        List<Element> items = new ArrayList<>();
        items.add(new Text("Apple"));

        MarkdownList list = new MarkdownList(items, false);
        items.add(new Text("Banana"));

        assertEquals("- Apple", list.toString());
    }

    @Test
    void shouldNotAllowModificationOfReturnedItems() {
        MarkdownList list = new MarkdownList(
                List.of(new Text("Apple")),
                false
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> list.getItems().add(new Text("Banana"))
        );
    }
}
