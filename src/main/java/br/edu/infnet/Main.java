package br.edu.infnet;

public class Main {
    public static void main(String[] args) {
        Client cliente = new Client("João", "joao@email.com");

        Order order = new Order(cliente);

        order.addItem(new Item("Notebook", 3500.0, 1));
        order.addItem(new Item("Mouse", 80.0, 2));

        order.processOrder();
    }
}