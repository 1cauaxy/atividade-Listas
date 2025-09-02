class Pedido {
    String descricao;
    Pedido proximo;

    public Pedido(String descricao) {
        this.descricao = descricao;
        this.proximo = null;
    }
}

class FilaPedidos {
    private Pedido inicio; 
    private Pedido fim;    

    
    public FilaPedidos() {
        this.inicio = null;
        this.fim = null;
    }

    
    public void adicionarPedido(String descricao) {
        Pedido novo = new Pedido(descricao);
        if (fim == null) { 
            inicio = fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        System.out.println("Pedido adicionado: " + descricao);
    }

    
    public void retirarPedido() {
        if (inicio == null) {
            System.out.println("Nenhum pedido na fila!");
            return;
        }
        System.out.println("Pedido retirado: " + inicio.descricao);
        inicio = inicio.proximo;
        if (inicio == null) { 
            fim = null;
        }
    }

    
    public void mostrarFila() {
        if (inicio == null) {
            System.out.println("Fila vazia!");
            return;
        }
        System.out.print("Pedidos na fila: ");
        Pedido atual = inicio;
        while (atual != null) {
            System.out.print(atual.descricao + " -> ");
            atual = atual.proximo;
        }
        System.out.println("FIM");
    }
}


public class RestauranteApp {
    public static void main(String[] args) {
        FilaPedidos fila = new FilaPedidos();

        fila.adicionarPedido("Pizza");
        fila.adicionarPedido("Hambúrguer");
        fila.adicionarPedido("Suco");

        fila.mostrarFila();

        fila.retirarPedido();
        fila.retirarPedido();

        fila.mostrarFila();
    }
}