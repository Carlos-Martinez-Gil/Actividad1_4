package es.cifpcarlos3_actividad1_3.Actividad1_4.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Grado implements Serializable {
    private String codigo;
    private String nombre;
    private String categoriaCodigo;
}
