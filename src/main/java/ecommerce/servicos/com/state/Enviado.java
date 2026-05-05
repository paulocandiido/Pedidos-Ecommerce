package ecommerce.servicos.com.state;

import ecommerce.servicos.com.domain.model.Pedido;

public class Enviado implements EstadoPedido {

    public void pagar(Pedido pedido) {
        throw new RuntimeException("Já enviado");
    }

    public void cancelar(Pedido pedido) {
        throw new RuntimeException("Não pode cancelar");
    }

    public void enviar(Pedido pedido) {}
}