package es.cifpcarlos3_actividad1_3.Actividad1_4.vo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import  java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ciclo implements Serializable {
    private String codigo;
    private String nombre;
    private int horas;
    private String familiaCodigo;
    private String gradoCodigo;

}
