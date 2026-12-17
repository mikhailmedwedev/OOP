package org.example.list;

import org.example.Element;

import java.util.Objects;

/**
 * Класс для создания задач в Markdown-списках.
 */
public class Task extends Element {
    private final String content;
    private final boolean completed;

    /**
     * Создаёт задачу.
     *
     * @param content содержимое задачи
     * @param completed true, если задача выполнена, иначе false
     */
    public Task(String content, boolean completed) {
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }

        this.content = content;
        this.completed = completed;
    }

    /**
     * Возвращает содержимое задачи.
     *
     * @return содержимое задачи
     */
    public String getContent() {
        return content;
    }

    /**
     * Проверяет, выполнена ли задача.
     *
     * @return true, если задача выполнена, иначе false
     */
    public boolean isCompleted() {
        return completed;
    }

    /**
     * Преобразует задачу в строку элемента списка.
     *
     * @return строковое представление задачи без маркера списка
     */
    public String toListItemString() {
        return (completed ? "[x]" : "[ ]") + " " + content;
    }

    /**
     * Преобразует задачу в строку Markdown.
     *
     * @return строковое представление задачи
     */
    @Override
    public String toString() {
        return "- " + toListItemString().replace("\n", "\n  ");
    }

    /**
     * Проверяет равенство задач.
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

        Task objTask = (Task) obj;
        return content.equals(objTask.content) && completed == objTask.completed;
    }

    /**
     * Возвращает хеш-код задачи.
     *
     * @return хеш-код задачи
     */
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content, completed);
    }
}
