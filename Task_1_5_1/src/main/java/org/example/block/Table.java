package org.example.block;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import org.example.Element;
import org.example.text.Text;

/**
 * Класс для создания таблиц Markdown.
 */
public class Table extends Element {
    private final List<List<Element>> rows;
    private final List<Integer> alignments;

    public static final int ALIGN_LEFT = -1;
    public static final int ALIGN_CENTER = 0;
    public static final int ALIGN_RIGHT = 1;

    /**
     * Создаёт таблицу с заданными строками и выравниванием столбцов.
     *
     * @param rows строки таблицы
     * @param alignments выравнивание каждого столбца
     */
    public Table(List<List<Element>> rows, List<Integer> alignments) {
        if (rows == null) {
            throw new IllegalArgumentException("Строки не должны быть null");
        }

        if (alignments == null) {
            throw new IllegalArgumentException("Выравнивание не должно быть null");
        }

        if (rows.isEmpty()) {
            throw new IllegalArgumentException("Строки таблицы не должны быть пустыми");
        }

        int columnCount = rows.get(0).size();

        if (columnCount == 0) {
            throw new IllegalArgumentException("В таблице должен быть хотя бы один столбец");
        }

        for (List<Element> row : rows) {
            if (row == null || row.isEmpty()) {
                throw new IllegalArgumentException("Строки таблицы не должны быть пустыми");
            }

            if (row.size() != columnCount) {
                throw new IllegalArgumentException(
                        "Строки должны иметь одинаковое количество столбцов");
            }

            for (Element element : row) {
                if (element == null) {
                    throw new IllegalArgumentException("Ячейки таблицы не должны быть null");
                }
            }
        }

        if (alignments.size() != columnCount) {
            throw new IllegalArgumentException("Выравнивание должно соответствовать числу колонок");
        }

        for (Integer alignment : alignments) {
            if (alignment == null
                    || (alignment != ALIGN_LEFT
                    && alignment != ALIGN_CENTER
                    && alignment != ALIGN_RIGHT)) {
                throw new IllegalArgumentException("Некорректное значение выравнивания");
            }
        }

        this.rows = rows.stream().map(List::copyOf).toList();
        this.alignments = List.copyOf(alignments);
    }

    /**
     * Возвращает строки таблицы.
     *
     * @return список строк таблицы
     */
    public List<List<Element>> getRows() {
        return rows;
    }

    /**
     * Возвращает выравнивание столбцов.
     *
     * @return список значений выравнивания
     */
    public List<Integer> getAlignments() {
        return alignments;
    }

    /**
     * Преобразует таблицу в строку Markdown.
     *
     * @return строковое представление таблицы
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < rows.get(0).size(); i++) {
            result.append("| ")
                    .append(rows.get(0).get(i).toString())
                    .append(" ");
        }
        result.append("|\n");

        for (int i = 0; i < alignments.size(); i++) {
            result.append("| ");

            if (alignments.get(i) == ALIGN_RIGHT) {
                result.append("------:");
            } else if (alignments.get(i) == ALIGN_LEFT) {
                result.append("------");
            } else if (alignments.get(i) == ALIGN_CENTER) {
                result.append(":-----:");
            }

            result.append(" ");
        }
        result.append("|\n");

        for (int i = 1; i < rows.size(); i++) {
            for (int j = 0; j < rows.get(i).size(); j++) {
                result.append("| ")
                        .append(rows.get(i).get(j).toString())
                        .append(" ");
            }
            result.append("|\n");
        }

        return result.toString();
    }

    /**
     * Проверяет равенство таблиц.
     *
     * @param obj объект для сравнения
     * @return true, если объекты равны
     */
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

        Table objTable = (Table) obj;
        return rows.equals(objTable.rows)
                && alignments.equals(objTable.alignments);
    }

    /**
     * Возвращает хеш-код таблицы.
     *
     * @return хеш-код таблицы
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), rows, alignments);
    }

    /**
     * Билдер таблиц Markdown.
     */
    public static class Builder {
        private List<List<Element>> rows = new ArrayList<>();
        private List<Integer> alignments = new ArrayList<>();
        private int rowLimit = Integer.MAX_VALUE;

        /**
         * Задаёт выравнивание столбцов.
         *
         * @param alignments значения выравнивания столбцов
         * @return текущий построитель таблицы
         */
        public Builder withAlignments(int... alignments) {
            this.alignments.clear();

            for (int alignment : alignments) {
                this.alignments.add(alignment);
            }

            return this;
        }

        /**
         * Задаёт максимальное количество строк таблицы.
         *
         * @param rowLimit максимальное количество строк
         * @return текущий построитель таблицы
         */
        public Builder withRowLimit(int rowLimit) {
            if (rowLimit <= 0) {
                throw new IllegalArgumentException("Лимит строк должен быть положительным");
            }

            this.rowLimit = rowLimit;

            return this;
        }

        /**
         * Добавляет строку в таблицу.
         *
         * @param elements элементы ячеек строки
         * @return текущий построитель таблицы
         */
        public Builder addRow(Object... elements) {
            if (rows.size() >= rowLimit) {
                throw new IllegalArgumentException("Превышен лимит строк");
            }

            List<Element> row = new ArrayList<>();

            for (Object element : elements) {
                if (element == null) {
                    throw new IllegalArgumentException("Ячейка не должна быть null");
                }

                if (element instanceof Element) {
                    row.add((Element) element);
                } else {
                    row.add(new Text(element.toString()));
                }
            }

            rows.add(row);

            return this;
        }

        /**
         * Создаёт таблицу с заданными параметрами.
         *
         * @return созданная таблица
         */
        public Table build() {
            return new Table(rows, alignments);
        }
    }
}
