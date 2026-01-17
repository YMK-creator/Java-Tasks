public class MyLinkedList<T> {

    private int size = 0;
    private Node<T> head;
    private Node<T> last;

    public MyLinkedList() {}

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(T element) {
        Node<T> newNode = new Node<>(element, null, head);

        if (head != null) {
            head.prev = newNode;
        } else {
            last = newNode;
        }

        head = newNode;
        size++;
    }

    public void addLast(T element) {
        Node<T> newNode = new Node<>(element, last, null);

        if (last != null) {
            last.next = newNode;
        } else {
            head = newNode;
        }

        last = newNode;
        size++;
    }

    public void add(int index, T element) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException();

        if (index == 0) {
            addFirst(element);
            return;
        }

        if (index == size) {
            addLast(element);
            return;
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        Node<T> prev = current.prev;
        Node<T> newNode = new Node<>(element, prev, current);

        prev.next = newNode;
        current.prev = newNode;

        size++;
    }

    public T getFirst() {
        if (head == null)
            throw new IllegalStateException();

        return head.element;
    }

    public T getLast() {
        if (last == null)
            throw new IllegalStateException();

        return last.element;
    }

    public T get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.element;
    }

    public void removeFirst() {
        if (head == null)
            throw new IllegalStateException();

        head = head.next;

        if (head != null) {
            head.prev = null;
        } else {
            last = null;
        }

        size--;
    }

    public void removeLast() {
        if (last == null)
            throw new IllegalStateException();

        last = last.prev;

        if (last != null) {
            last.next = null;
        } else {
            head = null;
        }

        size--;
    }

    public void remove(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        if (index == 0) {
            removeFirst();
            return;
        }

        if (index == size - 1) {
            removeLast();
            return;
        }

        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;

        size--;
    }

    public void print() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.element + " ");
            current = current.next;
        }
    }
}
