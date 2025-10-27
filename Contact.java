public class Contact {
    private String name;
    private String address;
    private String phone;

    public Contact(String name, String address, String phone) {
        this.name = name;
        this.address = address;
        this.phone = phone;
    }

    // Método necesario para búsquedas por nombre
    public String getName() {
        return name;
    }

    // Representación en texto del contacto
    public String toString() {
        return "Nombre: " + name + ", Dirección: " + address + ", Tel: " + phone;
    }
}
