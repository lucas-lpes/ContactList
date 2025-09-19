package model.entities;

public class Contact {
    private String name;
    private String numero;
    private String address;

    public String getName() {
        return name;
    }

    public String getNumero() {
        return numero;
    }

    public String getAddress() {
        return address;
    }

    public Contact(String name, String numero, String address) {
        this.name = name;
        this.numero = numero;
        this.address = address;
    }

}
