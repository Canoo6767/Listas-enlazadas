public class Pila<T> {
    private LinkedList<T> lista;

    public Pila() {
        lista = new LinkedList<>(false, false); // simplemente enlazada
    }

    public void push(T data) {
        Node<T> nuevo = new Node<>(data);
        nuevo.next = lista.getHead();
        lista.setHead(nuevo);
    }

    public T pop() {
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
