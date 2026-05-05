package ecommerce.servicos.com.repository;

import ecommerce.servicos.com.domain.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
