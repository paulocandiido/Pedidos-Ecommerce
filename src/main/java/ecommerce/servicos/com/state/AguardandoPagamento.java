package ecommerce.servicos.com.state;


import ecommerce.servicos.com.domain.model.Pedido;

public class AguardandoPagamento implements EstadoPedido {

    public void pagar(Pedido pedido) {
        pedido.setEstado("PAGO");
    }

    public void cancelar(Pedido pedido) {
        pedido.setEstado("CANCELADO");
    }

    public void enviar(Pedido pedido) {
        throw new RuntimeException("Precisa pagar antes");
    }
}