package steamverde.carrito.dto;

import lombok.Data;

@Data
public class JuegoDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private String categoria;
    private Integer stock;
}
