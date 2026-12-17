package org.example;

/**
 * Базовый абстрактный класс для всех элементов Markdown.
 * Определяет общие операции сериализации и сравнения элементов.
 */
public abstract class Element {

    /**
     * Преобразует элемент в строку в формате Markdown.
     *
     * @return строковое представление элемента
     */
    @Override
    public abstract String toString();

    /**
     * Проверяет равенство текущего элемента другому объекту.
     *
     * @param obj объект для сравнения
     * @return true, если объекты равны, иначе false
     */
    @Override
    public abstract boolean equals(Object obj);

    /**
     * Возвращает хеш-код элемента.
     *
     * @return хеш-код элемента
     */
    @Override
    public abstract int hashCode();
}
