import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Alumno: Diego Cano - Tecmilenio Santiago, NL");

        LinkedList<Contact> contactList = null;
        Pila<String> pila = new Pila<>();
        Cola<String> cola = new Cola<>();

        int option = -1;

        while (option != 0) {
            System.out.println("\n📋 MENÚ PRINCIPAL");
            System.out.println("1. Crear lista simplemente enlazada");
            System.out.println("2. Crear lista doblemente enlazada");
            System.out.println("3. Crear lista circular");
            System.out.println("4. Insertar contacto");
            System.out.println("5. Buscar contacto");
            System.out.println("6. Eliminar contacto");
            System.out.println("7. Mostrar lista");
            System.out.println("8. Probar pila");
            System.out.println("9. Probar cola");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");

            option = readInt();

            switch (option) {
                case 1:
                    contactList = new LinkedList<>(false, false);
                    System.out.println("✅ Lista simplemente enlazada creada.");
                    break;
                case 2:
                    contactList = new LinkedList<>(true, false);
                    System.out.println("✅ Lista doblemente enlazada creada.");
                    break;
                case 3:
                    contactList = new LinkedList<>(false, true);
                    System.out.println("✅ Lista circular creada.");
                    break;
                case 4:
                    if (contactList == null) {
                        System.out.println("⚠️ Primero crea una lista.");
                        break;
                    }
                    System.out.print("Nombre: ");
                    String name = readLine();
                    System.out.print("Dirección: ");
                    String address = readLine();
                    System.out.print("Teléfono: ");
                    String phone = readLine();
                    contactList.insert(new Contact(name, address, phone));
                    System.out.println("📇 Contacto insertado.");
                    break;
                case 5:
                    if (contactList == null) {
                        System.out.println("⚠️ Primero crea una lista.");
                        break;
                    }
                    System.out.print("Nombre a buscar: ");
                    String searchName = readLine();
                    boolean found = false;
                    Node<Contact> current = contactList.getHead();
                    do {
                        if (current == null) break;
                        if (current.data instanceof Contact) {
                            Contact c = (Contact) current.data;
                            if (c.getName().equals(searchName)) {
                                System.out.println("✅ Contacto encontrado: " + c);
                                found = true;
                                break;
                            }
                        }
                        current = current.next;
                    } while (current != null && (!contactList.isCircular()));
                    if (!found) System.out.println("❌ Contacto no encontrado.");
                    break;
                case 6:
                    if (contactList == null) {
                        System.out.println("⚠️ Primero crea una lista.");
                        break;
                    }
                    System.out.print("Nombre a eliminar: ");
                    String deleteName = readLine();
                    Node<Contact> temp = contactList.getHead();
                    Contact toDelete = null;
                    do {
                        if (temp == null) break;
                        if (temp.data instanceof Contact) {
                            Contact c = (Contact) temp.data;
                            if (c.getName().equals(deleteName)) {
                                toDelete = c;
                                break;
                            }
                        }
                        temp = temp.next;
                    } while (temp != null && (!contactList.isCircular()));
                    if (toDelete != null && contactList.delete(toDelete)) {
                        System.out.println("🗑️ Contacto eliminado.");
                    } else {
                        System.out.println("❌ Contacto no encontrado.");
                    }
                    break;
                case 7:
                    if (contactList == null) {
                        System.out.println("⚠️ Primero crea una lista.");
                        break;
                    }
                    System.out.println("📋 Lista de contactos:");
                    contactList.display();
                    break;
                case 8:
                    System.out.println("🧪 Prueba de pila:");
                    pila.push("Proceso A");
                    pila.push("Proceso B");
                    System.out.println("Tope de pila: " + pila.peek());
                    System.out.println("Elemento removido: " + pila.pop());
                    pila.mostrar();
                    break;
                case 9:
                    System.out.println("🧪 Prueba de cola:");
                    cola.enqueue("Proceso X");
                    cola.enqueue("Proceso Y");
                    System.out.println("Frente de cola: " + cola.peek());
                    System.out.println("Elemento removido: " + cola.dequeue());
                    cola.mostrar();
                    break;
                case 0:
                    System.out.println("👋 Saliendo...");
                    break;
                default:
                    System.out.println("❌ Opción inválida.");
            }
        }
    }

    public static int readInt() throws IOException {
        String input = readLine();
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static String readLine() throws IOException {
        StringBuilder sb = new StringBuilder();
        int ch;
        while ((ch = System.in.read()) != -1 && ch != '\n') {
            if (ch != '\r') sb.append((char) ch);
        }
        return sb.toString().trim();
    }
}
