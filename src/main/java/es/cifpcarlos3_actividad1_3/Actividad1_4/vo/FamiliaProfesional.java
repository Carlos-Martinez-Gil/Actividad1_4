package es.cifpcarlos3_actividad1_3.Actividad1_4.vo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.*;
import java.util.*;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class FamiliaProfesional implements Serializable {
    String codigo;
    String nombre;
}