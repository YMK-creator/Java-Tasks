import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyLinkedListTest {

    @Test
    void addFirst_toEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addFirst(10);

        assertEquals(1, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(10, list.getLast());
    }

    @Test
    void addFirst_toNonEmptyList() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addFirst(20);
        list.addFirst(10);

        assertEquals(2, list.size());
        assertEquals(10, list.getFirst());
        assertEquals(20, list.getLast());
    }

    @Test
    void addLast_toEmptyList() {
        MyLinkedList<String> list = new MyLinkedList<>();

        list.addLast("A");

        assertEquals(1, list.size());
        assertEquals("A", list.getFirst());
        assertEquals("A", list.getLast());
    }

    @Test
    void addLast_toNonEmptyList() {
        MyLinkedList<String> list = new MyLinkedList<>();

        list.addLast("A");
        list.addLast("B");

        assertEquals(2, list.size());
        assertEquals("B", list.getLast());
    }

    @Test
    void add_atBeginning() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.add(0, 1);

        assertEquals(1, list.size());
        assertEquals(1, list.getFirst());
    }

    @Test
    void add_inMiddle() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(1);
        list.addLast(3);
        list.add(1, 2);

        assertEquals(3, list.size());
        assertEquals(2, list.get(1));
    }

    @Test
    void add_atEnd() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(1);
        list.add(1, 2);

        assertEquals(2, list.size());
        assertEquals(2, list.getLast());
    }

    @Test
    void add_indexOutOfBounds() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.add(1, 10));
    }

    @Test
    void get_returnsCorrectElement() {
        MyLinkedList<String> list = new MyLinkedList<>();

        list.addLast("A");
        list.addLast("B");

        assertEquals("B", list.get(1));
    }

    @Test
    void get_indexOutOfBounds() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.get(0));
    }

    @Test
    void getFirst_and_getLast() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(1);
        list.addLast(2);

        assertEquals(1, list.getFirst());
        assertEquals(2, list.getLast());
    }

    @Test
    void removeFirst_singleElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addFirst(10);
        list.removeFirst();

        assertEquals(0, list.size());
    }

    @Test
    void removeFirst_fromMultipleElements() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(1);
        list.addLast(2);
        list.removeFirst();

        assertEquals(1, list.size());
        assertEquals(2, list.getFirst());
    }

    @Test
    void removeLast_singleElement() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(10);
        list.removeLast();

        assertEquals(0, list.size());
    }

    @Test
    void removeLast_fromMultipleElements() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(1);
        list.addLast(2);
        list.removeLast();

        assertEquals(1, list.size());
        assertEquals(1, list.getLast());
    }

    @Test
    void remove_fromMiddle() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);

        list.remove(1);

        assertEquals(2, list.size());
        assertEquals(3, list.get(1));
    }

    @Test
    void remove_indexOutOfBounds() {
        MyLinkedList<Integer> list = new MyLinkedList<>();

        assertThrows(IndexOutOfBoundsException.class,
                () -> list.remove(0));
    }
}
