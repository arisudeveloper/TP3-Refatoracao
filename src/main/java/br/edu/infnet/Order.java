package br.edu.infnet;

import java.util.*;

public class Order {
    private Client client;
    private List<Item> items = new ArrayList<>();
    private double discountRate = 0.1;

    public Order(Client client) {
        this.client = client;
    }

    public void addItem(Item item) {
        this.items.add(item);
    }

    public void processOrder() {
        printInvoice();
        sendConfirmation();
    }

    private void printInvoice() {
        System.out.println("Cliente: " + client.getName());

        for (Item item : items) {
            System.out.println(item.getInfo());
        }

        double subtotal = calculateSubtotal();
        double discount = DiscountPolicy.calculateDiscount(subtotal, discountRate);

        displayTotals(subtotal, discount);
    }

    private double calculateSubtotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    private void displayTotals(double subtotal, double discount) {
        System.out.println("Subtotal: R$" + subtotal);
        System.out.println("Desconto: R$" + discount);
        System.out.println("Total final: R$" + (subtotal - discount));
    }

    private void sendConfirmation() {
        String message = "Pedido recebido! Obrigado pela compra.";
        EmailService.sendEmail(client.getEmail(), message);
    }
}