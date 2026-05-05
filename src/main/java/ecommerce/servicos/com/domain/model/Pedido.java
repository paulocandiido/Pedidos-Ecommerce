package ecommerce.servicos.com.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double valor;

    private String estado;

    private String tipoFrete; // 👈 NOVO CAMPO

    public Pedido() {}

    public Pedido(double valor, String tipoFrete) {
        this.valor = valor;
        this.tipoFrete = tipoFrete;
        this.estado = "AGUARDANDO";
    }

    // GETTERS
    public Long getId() { return id; }

    public double getValor() { return valor; }

    public String getEstado() { return estado; }

    public String getTipoFrete() { return tipoFrete; } // 👈

    // SETTERS
    public void setValor(double valor) { this.valor = valor; }

    public void setEstado(String estado) { this.estado = estado; }

    public void setTipoFrete(String tipoFrete) { this.tipoFrete = tipoFrete; } // 👈
}