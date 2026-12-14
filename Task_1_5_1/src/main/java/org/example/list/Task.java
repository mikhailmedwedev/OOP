package org.example.list;

import org.example.Element;

import java.util.Objects;

public class Task extends Element {
    private final String content;
    private final boolean completed;

    public Task(String content, boolean completed) {
        if (content == null) {
            throw new IllegalArgumentException("Содержимое не должно быть null");
        }

        this.content = content;
        this.completed = completed;
    }

    public String getContent() {
        return content;
    }

    public boolean isCompleted() {
        return completed;
    }

    public String toListItemString() {
        return (completed ? "[x]" : "[ ]") + " " + content;
    }

    @Override
    public String toString() {
        return "- " + toListItemString().replace("\n", "\n  ");
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), content, completed);
    }
}
