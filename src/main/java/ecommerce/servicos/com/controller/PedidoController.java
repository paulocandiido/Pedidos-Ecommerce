package ecommerce.servicos.com.controller;

import ecommerce.servicos.com.domain.model.Pedido;
import ecommerce.servicos.com.dto.PedidoDTO;
import ecommerce.servicos.com.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedido")
public class PedidoController {

    @Autowired
    private PedidoService service;

    @PostMapping
    public Pedido criar(@RequestBody @Valid PedidoDTO dto) {
        return service.criar(dto);
    }

    @GetMapping
    public List<Pedido> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PutMapping("/{id}")
    public Pedido atualizar(@PathVariable Long id, @RequestBody PedidoDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }

    @PostMapping("/{id}/pagar")
    public void pagar(@PathVariable Long id) {
        service.pagar(id);
    }

    @PostMapping("/{id}/cancelar")
    public void cancelar(@PathVariable Long id) {
        service.cancelar(id);
    }

    @PostMapping("/{id}/enviar")
    public void enviar(@PathVariable Long id) {
        service.enviar(id);
    }

    @GetMapping("/{id}/frete")
    public double frete(@PathVariable Long id) {
        return service.calcularFrete(id);
    }
}