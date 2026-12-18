package org.example.inline;

/**
 * Класс для создания изображений Markdown.
 */
public class Image extends Link {

    /**
     * Создаёт изображение.
     *
     * @param text альтернативный текст изображения
     * @param url адрес изображения
     */
    public Image(String text, String url) {
        super(text, url);
    }

    /**
     * Преобразует изображение в строку Markdown.
     *
     * @return строковое представление изображения
     */
    @Override
    public String toString() {
        return "!" + super.toString();
    }
}