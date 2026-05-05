package ecommerce.servicos.com.state;

import ecommerce.servicos.com.domain.model.Pedido;

public interface EstadoPedido {
    void pagar(Pedido pedido);
    void cancelar(Pedido pedido);
    void enviar(Pedido pedido);
}
