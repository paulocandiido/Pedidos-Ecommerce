package ecommerce.servicos.com.service;

import ecommerce.servicos.com.domain.model.Pedido;
import ecommerce.servicos.com.strategy.FreteAereo;
import ecommerce.servicos.com.strategy.FreteStrategy;
import ecommerce.servicos.com.strategy.FreteTerrestre;
import ecommerce.servicos.com.dto.PedidoDTO;
import ecommerce.servicos.com.repository.PedidoRepository;
import ecommerce.servicos.com.state.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository repo;

    private EstadoPedido getEstado(String estado) {
        return switch (estado) {
            case "PAGO" -> new PagamentoEfetuado();
            case "ENVIADO" -> new Enviado();
            case "CANCELADO" -> new Cancelado();
            default -> new AguardandoPagamento();
        };
    }

    public Pedido criar(PedidoDTO dto) {
        Pedido pedido = new Pedido();
        pedido.setValor(dto.valor);
        pedido.setTipoFrete(dto.tipoFrete);
        pedido.setEstado("AGUARDANDO");
        return repo.save(pedido);
    }

    public List<Pedido> listar() {
        return repo.findAll();
    }

    public Pedido buscar(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public Pedido atualizar(Long id, PedidoDTO dto) {
        Pedido p = repo.findById(id).orElseThrow();
        p.setValor(dto.valor);
        p.setTipoFrete(dto.tipoFrete);
        return repo.save(p);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }

    public double calcularFrete(Long id) {
        Pedido p = repo.findById(id).orElseThrow();

        FreteStrategy frete;

        if (p.getTipoFrete().equalsIgnoreCase("AEREO")) {
            frete = new FreteAereo();
        } else if (p.getTipoFrete().equalsIgnoreCase("TERRESTRE")) {
            frete = new FreteTerrestre();
        } else {
            throw new RuntimeException("Tipo de frete inválido");
        }

        return frete.calcular(p.getValor());
    }

    public void pagar(Long id) {
        Pedido p = repo.findById(id).orElseThrow();
        getEstado(p.getEstado()).pagar(p);
        repo.save(p);
    }

    public void cancelar(Long id) {
        Pedido p = repo.findById(id).orElseThrow();
        getEstado(p.getEstado()).cancelar(p);
        repo.save(p);
    }

    public void enviar(Long id) {
        Pedido p = repo.findById(id).orElseThrow();
        getEstado(p.getEstado()).enviar(p);
        repo.save(p);
    }
}