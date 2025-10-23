package es.cifpcarlos3_actividad1_3.Actividad1_4;
import es.cifpcarlos3_actividad1_3.Actividad1_4.vo.Ciclo;
import es.cifpcarlos3_actividad1_3.Actividad1_4.vo.FamiliaProfesional;
import es.cifpcarlos3_actividad1_3.Actividad1_4.vo.Grado;

import java.io.*;
import java.util.*;


public class GestorFormacion2 implements Serializable {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Error, falta informacion");
            System.exit(1);
        }
        File pathFamilia = new File("/src/main/java/es/cifpcarlos3_actividad1_3/Actividad1_4/familiaProfesional.csv");
        File pathGrado = new File("/src/main/java/es/cifpcarlos3_actividad1_3/Actividad1_4/gradoProfesional.csv");
        File pathCiclo = new File("src/main/java/es/cifpcarlos3_actividad1_3/Actividad1_4/cicloProfesional.csv");

        String codigoFamilia = args[0];
        String codigoGrado = args[1];
    }
    public static Grado cargarGrado(File pathGrado, String codigoGrado) {
        Grado grado = null;
        try(FileReader fr = new FileReader(pathGrado);
            BufferedReader br = new BufferedReader(fr)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("#");
                for (int i = 1; i < partes.length; i++) {
                    partes[i] = partes[i].trim();
                }
                if (partes[0].equals(codigoGrado)) {
                    grado = new Grado(partes[0], partes[1], partes[2]);
                }
            }
        }
        catch(IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return grado;
    }
    public static FamiliaProfesional cargarFamilia(File pathFamilia, String codigoFamilia) {
        FamiliaProfesional familia = null;
        try (FileReader fileReader = new FileReader(pathFamilia)) {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String lineas;
            while ((lineas = bufferedReader.readLine()) != null) {
                String[] partes = lineas.split("=");
                for (int i = 1; i < partes.length; i++) {
                    partes[i] = partes[i].trim();
                }
                if (partes[0].equals(codigoFamilia)) {
                    FamiliaProfesional familiaProfesional = new FamiliaProfesional(partes[0], partes[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return familia;
    }
    public static List<Ciclo> cargarCiclos(File pathCiclo, String codigoCiclo, String codigoFamilia, String codigoGrado) {
        Ciclo ciclo = null;
        List<Ciclo> ciclos = new ArrayList<>();
        try (FileReader fileReader = new FileReader(pathCiclo)) {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String lineas;
            while ((lineas = bufferedReader.readLine()) != null) {
            String[] partes = lineas.split("#");
            for (int i = 1; i < partes.length; i++) {
                partes[i] = partes[i].trim();
            }
            if (partes[0].equals(codigoCiclo)) {
                ciclo = new Ciclo(partes[0], partes[1], Integer.parseInt(partes[2]), partes[3], partes[4]);
            }
            }
        }catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        return ciclos;
    }
}