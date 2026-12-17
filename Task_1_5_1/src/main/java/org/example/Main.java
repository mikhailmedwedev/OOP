package org.example;

import org.example.block.Table;
import org.example.text.Text;

/**
 * Демонстрация создания Markdown-таблицы.
 */
public class Main {

    /**
     * Запускает программу и выводит созданную таблицу.
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        Table.Builder tableBuilder = new Table.Builder()
                .withAlignments(Table.ALIGN_RIGHT, Table.ALIGN_LEFT)
                .withRowLimit(8)
                .addRow("Index", "Random");

        tableBuilder.addRow(1, new Text.Bold("8"));
        tableBuilder.addRow(2, 5);

        Table table = tableBuilder.build();

        System.out.println(table);
    }
}
