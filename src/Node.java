public class Node<T> {
    T element;
    Node<T> next;
    Node<T> prev;

    public Node(T element, Node<T> prev, Node<T> next) {
        this.element = element;
        this.prev = prev;
        this.next = next;
    }

    
}
