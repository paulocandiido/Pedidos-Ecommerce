package ecommerce.servicos.com.state;

import ecommerce.servicos.com.domain.model.Pedido;

public class Cancelado implements EstadoPedido {

    public void pagar(Pedido pedido) {
        throw new RuntimeException("Pedido cancelado");
    }

    public void cancelar(Pedido pedido) {}
    public void enviar(Pedido pedido) {}
}
