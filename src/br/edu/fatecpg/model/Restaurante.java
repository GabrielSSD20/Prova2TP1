package src.br.edu.fatecpg.model;

import java.util.ArrayList;

public class Restaurante {
    private ArrayList<Pedido> pedidos;

    public Restaurante() { pedidos = new ArrayList<>(); }
    public void adicionarPedido(Pedido pedido) { pedidos.add(pedido); }

    public void removerPedido(int numeroPedido) {
        for (int i = 0; i < pedidos.size(); i++) {
            if (pedidos.get(i).getNumero() == numeroPedido) {
                pedidos.remove(i);
                System.out.println("Pedido " + numeroPedido + " removido.");
                return;
            }
        }
        System.out.println("Pedido " + numeroPedido + " não encontrado.");
    }

    public Pedido buscarPedido(int numeroPedido) {
        for (Pedido pedido : pedidos) {
            if (pedido.getNumero() == numeroPedido) return pedido;
        }
        return null;
    }

    public void exibirPedidos() {
        System.out.println("\n===== PEDIDOS DO RESTAURANTE =====");
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido cadastrado.");
            return;
        }
        for (Pedido pedido : pedidos) System.out.println(pedido);
    }
}
