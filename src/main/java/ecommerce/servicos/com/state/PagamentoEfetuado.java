package ecommerce.servicos.com.state;

import ecommerce.servicos.com.domain.model.Pedido;

public class PagamentoEfetuado implements EstadoPedido {

    public void pagar(Pedido pedido) {
        throw new RuntimeException("Já pago");
    }

    public void cancelar(Pedido pedido) {
        throw new RuntimeException("Não pode cancelar");
    }

    public void enviar(Pedido pedido) {
        pedido.setEstado("ENVIADO");
    }
}