public class LinkedList<T> {
    private Node<T> head;
    private boolean isDoubly;
    private boolean isCircular;

    public LinkedList(boolean isDoubly, boolean isCircular) {
        this.head = null;
        this.isDoubly = isDoubly;
        this.isCircular = isCircular;
    }

    // Inserta al final de la lista
    public void insert(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            if (isCircular) head.next = head;
            return;
        }

        Node<T> current = head;
        while (current.next != null && (!isCircular || current.next != head)) {
            current = current.next;
        }

        current.next = newNode;
        if (isDoubly) newNode.prev = current;
        if (isCircular) newNode.next = head;
    }

    // Elimina el nodo que contiene el dato
    public boolean delete(T data) {
        if (head == null) return false;

        Node<T> current = head;
        Node<T> prev = null;

        do {
            if (current.data.equals(data)) {
                if (prev != null) {
                    prev.next = current.next;
                    if (isDoubly && current.next != null) current.next.prev = prev;
                } else {
                    head = current.next;
                    if (isCircular && head != null) {
                        Node<T> tail = head;
                        while (tail.next != current) tail = tail.next;
                        tail.next = head;
                    }
                }
                return true;
            }
            prev = current;
            current = current.next;
        } while (current != null && (!isCircular || current != head));

        return false;
    }

    // Busca si existe el dato
    public boolean search(T data) {
        Node<T> current = head;
        do {
            if (current == null) break;
            if (current.data.equals(data)) return true;
            current = current.next;
        } while (current != null && (!isCircular || current != head));
        return false;
    }

    // Muestra todos los nodos
    public void display() {
        System.out.println("Tipo de lista: " + 
            (isCircular ? "Circular" : isDoubly ? "Doblemente enlazada" : "Simplemente enlazada"));

        Node<T> current = head;
        do {
            if (current == null) break;
            System.out.println(current.data.toString());
            current = current.next;
        } while (current != null && (!isCircular || current != head));
    }

    // Permite acceso al head (para pilas y colas)
    public Node<T> getHead() {
        return head;
    }

    public void setHead(Node<T> newHead) {
        this.head = newHead;
    }

    public boolean isCircular() {
        return isCircular;
    }
}
