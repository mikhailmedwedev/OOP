package org.example.list;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaskTest {

    @Test
    void shouldCreateCompletedTask() {
        Task task = new Task("Finish homework", true);

        assertEquals("Finish homework", task.getContent());
        assertTrue(task.isCompleted());
        assertEquals("[x] Finish homework", task.toListItemString());
        assertEquals("- [x] Finish homework", task.toString());
    }

    @Test
    void shouldCreateIncompleteTask() {
        Task task = new Task("Finish homework", false);

        assertEquals("Finish homework", task.getContent());
        assertFalse(task.isCompleted());
        assertEquals("[ ] Finish homework", task.toListItemString());
        assertEquals("- [ ] Finish homework", task.toString());
    }

    @Test
    void shouldFormatMultilineTask() {
        Task task = new Task("First line\nSecond line", true);

        assertEquals(
                "[x] First line\nSecond line",
                task.toListItemString()
        );

        assertEquals(
                "- [x] First line\n  Second line",
                task.toString()
        );
    }

    @Test
    void shouldSupportEmptyContent() {
        Task task = new Task("", false);

        assertEquals("", task.getContent());
        assertEquals("[ ] ", task.toListItemString());
        assertEquals("- [ ] ", task.toString());
    }

    @Test
    void shouldThrowExceptionWhenContentIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Task(null, false)
        );
    }

    @Test
    void shouldBeEqualWhenContentAndStatusAreTheSame() {
        Task first = new Task("Finish homework", true);
        Task second = new Task("Finish homework", true);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenContentIsDifferent() {
        Task first = new Task("Finish homework", true);
        Task second = new Task("Clean room", true);

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualWhenCompletionStatusIsDifferent() {
        Task completed = new Task("Finish homework", true);
        Task incomplete = new Task("Finish homework", false);

        assertNotEquals(completed, incomplete);
    }

    @Test
    void shouldBeEqualToItself() {
        Task task = new Task("Finish homework", true);

        assertEquals(task, task);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Task task = new Task("Finish homework", true);

        assertNotEquals(null, task);
        assertNotEquals("Finish homework", task);
    }
}
