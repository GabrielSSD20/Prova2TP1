package src.br.edu.fatecpg.view;

import src.br.edu.fatecpg.model.ItemPedido;
import src.br.edu.fatecpg.model.Pedido;
import src.br.edu.fatecpg.model.Restaurante;

public class Main {
    public static void main(String[] args) {
        Restaurante restaurante = new Restaurante();

        ItemPedido pizza = new ItemPedido("Pizza", 2, 35.00);
        ItemPedido refrigerante = new ItemPedido("Refrigerante", 2, 7.00);
        ItemPedido batata = new ItemPedido("Batata Frita", 1, 20.00);

        Pedido pedido1 = new Pedido(1);
        pedido1.adicionarItem(pizza);
        pedido1.adicionarItem(refrigerante);
        pedido1.adicionarItem(batata);
        pedido1.reservarMesa(5);
        restaurante.adicionarPedido(pedido1);

        System.out.println("===== PEDIDO =====");
        System.out.println(pedido1);
        pedido1.exibirItens();
        System.out.printf("Total do pedido: R$ %.2f%n", pedido1.calcularTotalPedido());

        ItemPedido hamburguer = new ItemPedido("Hambúrguer", 2, 25.00);
        ItemPedido suco = new ItemPedido("Suco", 2, 8.00);
        Pedido pedido2 = new Pedido(2);
        pedido2.adicionarItem(hamburguer);
        pedido2.adicionarItem(suco);
        pedido2.reservarMesa(8);
        restaurante.adicionarPedido(pedido2);

        restaurante.exibirPedidos();

        System.out.println("\n===== BUSCA DE PEDIDO =====");
        Pedido encontrado = restaurante.buscarPedido(1);
        if (encontrado != null) System.out.println("Pedido encontrado: " + encontrado);
        else System.out.println("Pedido não encontrado.");

        System.out.println("\n===== REMOÇÃO =====");
        restaurante.removerPedido(2);
        restaurante.exibirPedidos();
    }
}
