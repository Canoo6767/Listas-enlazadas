public class Cola<T> {
    private LinkedList<T> lista;

    public Cola() {
        lista = new LinkedList<>(false, false); // simplemente enlazada
    }

    public void enqueue(T data) {
        lista.insert(data); // inserta al final
    }

    public T dequeue() {
        Node<T> head = lista.getHead();
        if (head == null) return null;
        lista.setHead(head.next);
        return head.data;
    }

    public T peek() {
        Node<T> head = lista.getHead();
        return head != null ? head.data : null;
    }

    public void mostrar() {
        lista.display();
    }
}
