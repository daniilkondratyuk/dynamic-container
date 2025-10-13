package ru.vsu;

import java.util.Arrays;
import java.util.Objects;

/**
 * Универсальный класс-контейнер для хранения объектов любого типа.
 * Реализован на основе динамического массива.
 *
 * @param <T> Тип элементов, хранимых в контейнере.
 * @author Your Name
 * @version 1.0
 */
public class ObjectContainer<T> {

    /**
     * Внутренний массив для хранения элементов.
     * Используем Object[] т.к. в Java нельзя создать массив дженериков напрямую.
     */
    private Object[] elements;

    /**
     * Текущее количество элементов в контейнере.
     */
    private int size;

    /**
     * Начальная емкость контейнера по умолчанию.
     */
    private static final int DEFAULT_CAPACITY = 10;

    /**
     * Конструктор, создающий контейнер с емкостью по умолчанию.
     */
    public ObjectContainer() {
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    /**
     * Конструктор, создающий контейнер с заданной начальной емкостью.
     *
     * @param initialCapacity Начальная емкость.
     * @throws IllegalArgumentException если initialCapacity меньше 0.
     */
    public ObjectContainer(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }

    /**
     * Добавляет элемент в конец контейнера.
     * Если массив заполнен, его емкость удваивается.
     *
     * @param element Элемент для добавления.
     */
    public void add(T element) {
        ensureCapacity();
        elements[size++] = element;
    }

    /**
     * Возвращает элемент по указанному индексу.
     *
     * @param index Индекс извлекаемого элемента.
     * @return Элемент по указанному индексу.
     * @throws IndexOutOfBoundsException если индекс выходит за пределы
     *                                   ({@code index < 0 || index >= size}).
     */
    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    /**
     * Удаляет элемент по указанному индексу.
     * Все последующие элементы сдвигаются влево.
     *
     * @param index Индекс удаляемого элемента.
     * @return Удаленный элемент.
     * @throws IndexOutOfBoundsException если индекс выходит за пределы
     *                                   ({@code index < 0 || index >= size}).
     */
    @SuppressWarnings("unchecked")
    public T remove(int index) {
        checkIndex(index);
        T oldValue = (T) elements[index];

        int numToMove = size - index - 1;
        if (numToMove > 0) {
            // Сдвигаем часть массива влево на одну позицию
            System.arraycopy(elements, index + 1, elements, index, numToMove);
        }

        // Очищаем последний элемент и уменьшаем размер
        elements[--size] = null;

        return oldValue;
    }

    /**
     * Возвращает текущее количество элементов в контейнере.
     *
     * @return Количество элементов.
     */
    public int size() {
        return size;
    }

    /**
     * Проверяет, нужно ли увеличить емкость внутреннего массива.
     * Если массив заполнен, создает новый массив удвоенной емкости.
     */
    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = elements.length == 0 ? DEFAULT_CAPACITY : elements.length * 2;
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    /**
     * Проверяет, находится ли индекс в допустимых границах.
     *
     * @param index Индекс для проверки.
     * @throws IndexOutOfBoundsException если индекс некорректен.
     */
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    /**
     * Возвращает строковое представление контейнера.
     *
     * @return Строка вида "[element1, element2, ...]".
     */
    @Override
    public String toString() {
        if (size == 0) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < size; i++) {
            sb.append(Objects.toString(elements[i]));
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
        return sb.toString();
    }
}