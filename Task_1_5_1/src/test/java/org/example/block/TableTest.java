package org.example.block;

import org.example.Element;
import org.example.text.Text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TableTest {

    @Test
    void shouldCreateTable() {
        Table table = new Table(
                List.of(
                        List.of(new Text("Name"), new Text("Age")),
                        List.of(new Text("Alice"), new Text("20"))
                ),
                List.of(Table.ALIGN_LEFT, Table.ALIGN_CENTER)
        );

        assertEquals(2, table.getRows().size());
        assertEquals(2, table.getAlignments().size());
    }

    @Test
    void shouldFormatTable() {
        Table table = new Table(
                List.of(
                        List.of(new Text("Name"), new Text("Age")),
                        List.of(new Text("Alice"), new Text("20"))
                ),
                List.of(Table.ALIGN_LEFT, Table.ALIGN_CENTER)
        );

        assertEquals(
                "| Name | Age |\n"
                        + "| ------ | :-----: |\n"
                        + "| Alice | 20 |\n",
                table.toString()
        );
    }

    @Test
    void shouldFormatAllAlignmentTypes() {
        Table table = new Table(
                List.of(
                        List.of(
                                new Text("Left"),
                                new Text("Center"),
                                new Text("Right")
                        )
                ),
                List.of(
                        Table.ALIGN_LEFT,
                        Table.ALIGN_CENTER,
                        Table.ALIGN_RIGHT
                )
        );

        assertEquals(
                "| Left | Center | Right |\n"
                        + "| ------ | :-----: | ------: |\n",
                table.toString()
        );
    }

    @Test
    void shouldSupportSingleCellTable() {
        Table table = new Table(
                List.of(List.of(new Text("Value"))),
                List.of(Table.ALIGN_LEFT)
        );

        assertEquals(
                "| Value |\n| ------ |\n",
                table.toString()
        );
    }

    @Test
    void shouldThrowExceptionWhenRowsAreNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(null, List.of(Table.ALIGN_LEFT))
        );
    }

    @Test
    void shouldThrowExceptionWhenAlignmentsAreNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        List.of(List.of(new Text("Value"))),
                        null
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenRowsAreEmpty() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(List.of(), List.of())
        );
    }

    @Test
    void shouldThrowExceptionWhenFirstRowIsEmpty() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        List.of(List.of()),
                        List.of()
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenRowIsNull() {
        List<List<Element>> rows = Arrays.asList(
                List.of(new Text("Name")),
                null
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(rows, List.of(Table.ALIGN_LEFT))
        );
    }

    @Test
    void shouldThrowExceptionWhenRowIsEmpty() {
        List<List<Element>> rows = List.of(
                List.of(new Text("Name")),
                List.of()
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(rows, List.of(Table.ALIGN_LEFT))
        );
    }

    @Test
    void shouldThrowExceptionWhenRowsHaveDifferentColumnCounts() {
        List<List<Element>> rows = List.of(
                List.of(new Text("Name"), new Text("Age")),
                List.of(new Text("Alice"))
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        rows,
                        List.of(Table.ALIGN_LEFT, Table.ALIGN_LEFT)
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenCellIsNull() {
        List<Element> row = new ArrayList<>();
        row.add(new Text("Name"));
        row.add(null);

        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        List.of(row),
                        List.of(Table.ALIGN_LEFT, Table.ALIGN_LEFT)
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenAlignmentCountIsIncorrect() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        List.of(
                                List.of(new Text("Name"), new Text("Age"))
                        ),
                        List.of(Table.ALIGN_LEFT)
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenAlignmentIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        List.of(List.of(new Text("Name"))),
                        Arrays.asList((Integer) null)
                )
        );
    }

    @Test
    void shouldThrowExceptionWhenAlignmentIsInvalid() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table(
                        List.of(List.of(new Text("Name"))),
                        List.of(5)
                )
        );
    }

    @Test
    void shouldBeEqualWhenRowsAndAlignmentsAreTheSame() {
        Table first = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        Table second = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenRowsAreDifferent() {
        Table first = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        Table second = new Table(
                List.of(List.of(new Text("Age"))),
                List.of(Table.ALIGN_LEFT)
        );

        assertNotEquals(first, second);
    }

    @Test
    void shouldNotBeEqualWhenAlignmentsAreDifferent() {
        Table first = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        Table second = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_RIGHT)
        );

        assertNotEquals(first, second);
    }

    @Test
    void shouldBeEqualToItself() {
        Table table = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        assertEquals(table, table);
    }

    @Test
    void shouldNotBeEqualToNullOrAnotherType() {
        Table table = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        assertNotEquals(null, table);
        assertNotEquals("Name", table);
    }

    // Builder tests

    @Test
    void shouldBuildTable() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT, Table.ALIGN_RIGHT)
                .addRow("Name", "Age")
                .addRow("Alice", 20)
                .build();

        assertEquals(
                "| Name | Age |\n"
                        + "| ------ | ------: |\n"
                        + "| Alice | 20 |\n",
                table.toString()
        );
    }

    @Test
    void shouldConvertObjectsToText() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow(123)
                .build();

        assertEquals(
                "| 123 |\n| ------ |\n",
                table.toString()
        );
    }

    @Test
    void shouldPreserveElementsInBuilder() {
        Text.Bold bold = new Text.Bold("Important");

        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .addRow(bold)
                .build();

        assertEquals(
                "| **Important** |\n| ------ |\n",
                table.toString()
        );
    }

    @Test
    void shouldThrowExceptionWhenBuilderHasNoRows() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table.Builder()
                        .withAlignments(Table.ALIGN_LEFT)
                        .build()
        );
    }

    @Test
    void shouldThrowExceptionWhenBuilderHasNoAlignments() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table.Builder()
                        .addRow("Name")
                        .build()
        );
    }

    @Test
    void shouldSetRowLimit() {
        Table table = new Table.Builder()
                .withAlignments(Table.ALIGN_LEFT)
                .withRowLimit(2)
                .addRow("Header")
                .addRow("Value")
                .build();

        assertTrue(table.toString().contains("Value"));
    }

    @Test
    void shouldThrowExceptionWhenRowLimitIsExceeded() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table.Builder()
                        .withAlignments(Table.ALIGN_LEFT)
                        .withRowLimit(1)
                        .addRow("Header")
                        .addRow("Value")
        );
    }

    @Test
    void shouldThrowExceptionWhenRowLimitIsNotPositive() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table.Builder().withRowLimit(0)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new Table.Builder().withRowLimit(-1)
        );
    }

    @Test
    void shouldThrowExceptionWhenBuilderCellIsNull() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new Table.Builder()
                        .addRow("Name", (Object) null)
        );
    }

    @Test
    void shouldNotChangeWhenOriginalRowsAreModified() {
        List<List<Element>> rows = new ArrayList<>();
        rows.add(new ArrayList<>(List.of(new Text("Name"))));

        Table table = new Table(rows, List.of(Table.ALIGN_LEFT));

        rows.get(0).clear();
        rows.clear();

        assertEquals("| Name |\n| ------ |\n", table.toString());
    }

    @Test
    void shouldNotChangeWhenOriginalAlignmentsAreModified() {
        List<Integer> alignments = new ArrayList<>(List.of(Table.ALIGN_LEFT));

        Table table = new Table(
                List.of(List.of(new Text("Name"))),
                alignments
        );

        alignments.set(0, Table.ALIGN_RIGHT);

        assertEquals(
                "| Name |\n| ------ |\n",
                table.toString()
        );
    }

    @Test
    void shouldNotAllowModificationThroughGetters() {
        Table table = new Table(
                List.of(List.of(new Text("Name"))),
                List.of(Table.ALIGN_LEFT)
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> table.getRows().clear()
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> table.getRows().get(0).clear()
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> table.getAlignments().clear()
        );
    }
}
