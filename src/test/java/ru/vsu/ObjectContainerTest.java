package ru.vsu;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-тесты для класса ObjectContainer.
 */
class ObjectContainerTest {

    private ObjectContainer<String> container;

    // Этот метод будет выполняться перед каждым тестом
    @BeforeEach
    void setUp() {
        container = new ObjectContainer<>();
    }

    @Test
    void testAddAndGet() {
        container.add("Apple");
        container.add("Banana");

        assertEquals(2, container.size());
        assertEquals("Apple", container.get(0));
        assertEquals("Banana", container.get(1));
    }

    @Test
    void testRemove() {
        container.add("A");
        container.add("B");
        container.add("C");

        String removedElement = container.remove(1); // Удаляем "B"

        assertEquals("B", removedElement);
        assertEquals(2, container.size());
        assertEquals("C", container.get(1)); // "C" теперь на месте "B"
    }

    @Test
    void testArrayGrowth() {
        // Создаем контейнер с начальной емкостью 2
        ObjectContainer<Integer> intContainer = new ObjectContainer<>(2);
        intContainer.add(1);
        intContainer.add(2);

        // Сейчас массив полон. Следующее добавление вызовет его расширение
        assertDoesNotThrow(() -> intContainer.add(3));

        assertEquals(3, intContainer.size());
        assertEquals(3, intContainer.get(2));
    }

    @Test
    void testGetOutOfBounds() {
        container.add("One");
        // Проверяем, что будет выброшено исключение при доступе к неверному индексу
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> container.get(-1));
    }

    @Test
    void testRemoveFromEmptyContainer() {
        assertThrows(IndexOutOfBoundsException.class, () -> container.remove(0));
    }

    @Test
    void testToString() {
        assertEquals("[]", container.toString());
        container.add("Hello");
        container.add("World");
        assertEquals("[Hello, World]", container.toString());
    }
}