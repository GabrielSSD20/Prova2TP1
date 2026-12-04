package src.br.edu.fatecpg.model;

import java.util.ArrayList;

public class Pedido {
    private int numero;
    private ArrayList<ItemPedido> itens;
    private int mesaReservada;
    private final double TAXA_ENTREGA = 5.00;

    public Pedido(int numero) {
        this.numero = numero;
        this.itens = new ArrayList<>();
        this.mesaReservada = 0;
    }

    public int getNumero() { return numero; }
    public ArrayList<ItemPedido> getItens() { return itens; }
    public int getMesaReservada() { return mesaReservada; }

    public double calcularTotalPedido() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.getQuantidade() * item.getPrecoUnitario();
        }
        return total + TAXA_ENTREGA;
    }

    public void adicionarItem(ItemPedido item) { itens.add(item); }
    public void removerItem(ItemPedido item) { itens.remove(item); }
    public void reservarMesa(int numeroMesa) { mesaReservada = numeroMesa; }

    public void exibirItens() {
        System.out.println("Itens do pedido " + numero + ":");
        for (ItemPedido item : itens) System.out.println(item);
    }

    @Override
    public String toString() {
        return "Pedido número: " + numero + " | Mesa: " +
                (mesaReservada == 0 ? "Não reservada" : mesaReservada);
    }
}
