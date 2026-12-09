package entity;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class PedidosEntity {

    private int id;
    private int idUsuario;
    private int idPizza;
    private LocalDateTime fecha;
    private int cantidad;
    private double precio;
    private double importe;
    private String estado;


}
