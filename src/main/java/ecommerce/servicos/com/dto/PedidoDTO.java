package ecommerce.servicos.com.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PedidoDTO {

    @NotNull
    @Positive
    public Double valor;

    @NotBlank
    public String tipoFrete;
}
