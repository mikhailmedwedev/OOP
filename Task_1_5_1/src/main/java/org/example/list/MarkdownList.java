package org.example.list;

import org.example.Element;

import java.util.List;
import java.util.Objects;

public class MarkdownList extends Element {
    private final List<Element> items;
    private final boolean ordered;

    public MarkdownList(List<Element> items, boolean ordered) {
        if (items == null) {
            throw new IllegalArgumentException("Список не должен быть null");
        }
        for (Element item : items) {
            if (item == null) {
                throw new IllegalArgumentException("Элементы списка не должны быть null");
            }
        }

        this.items = List.copyOf(items);
        this.ordered = ordered;
    }

    public List<Element> getItems() {
        return items;
    }

    public boolean isOrdered() {
        return ordered;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        int itemsSize = items.size();
        for (int i = 0; i < itemsSize; i++) {
            String prefix;

            if (ordered) {
                prefix = (i + 1) + ". ";
            } else {
                prefix = "- ";
            }

            String indent = " ".repeat(prefix.length());
            Element item = items.get(i);
            String content;

            if (item instanceof Task) {
                content = ((Task) item).toListItemString();
            } else {
                content = item.toString();
            }

            result.append(prefix);
            result.append(content.replace("\n", "\n" + indent));

            if (i < itemsSize - 1) {
                result.append("\n");
            }
        }

        return result.toString();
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

        MarkdownList objMarkdownList = (MarkdownList) obj;
        return items.equals(objMarkdownList.items) && ordered == objMarkdownList.ordered;
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), items, ordered);
    }
}
