package data;
/**
 * Esta clase se encarga de la gestion de datos y operaciones de bùsqueda de trabajadores.
 * Permite la creacion, Escritura, y lectura de archivos txt, tambien filtra informacion basado en los distintos criterios.
 *
 * @author Giuseppe Sabaini
 * @version 1.0
 */

import model.Trabajador;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class GestorDatos {


    public GestorDatos()
    {
        CreaLlenaArchivo();
    }

    public void CreaLlenaArchivo()
    {
        //Aca Creo el archivo txt
        FileWriter archivo = null;
        PrintWriter escribir = null;
        Path rutaArchivo = Paths.get("resources", "tours.txt");


        try {

            archivo = new FileWriter(rutaArchivo.toFile());
            escribir = new PrintWriter(archivo);

            //Esto es para ingresar la informacion en el archivo txt
            escribir.println("Jerrie;Guia Turistico;24;Llanquihue;20000");
            escribir.println("Pantera;Operador Local;41;Valparaiso;42000");
            escribir.println("Mateo;Proveedor de Alojamiento;22;Arica;12000");
            escribir.println("Valentina;Guia Turistica;30;Los Lagos;23000");
            escribir.println("Dodi;Operador Local;33;Santiago;80000");
            escribir.close();


            System.out.println("Archivo creado correctamente.");
            System.out.println("El archivo datos.txt ya existe.");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }

    public static ArrayList<Trabajador> trabajador() {

        // Aca creamos una lista donde se guardaran los trabajadores
        ArrayList<Trabajador> trabajadores = new ArrayList<>();

        try {

            // Esto construye una ruta para guardarla en una variable
            Path rutaArchivo = Paths.get("resources", "tours.txt");

            // Esto lee todas las lineas del archivo
            for (String linea : Files.readAllLines(rutaArchivo)) {

                // Esto ignora lineas vacias
                if (linea.trim().isEmpty()) {
                    continue;
                }

                // Esto separa las lineas que tengan ;
                String[] datos = linea.split(";");

                // Crea un nuevo Objeto Trabajador
                Trabajador trabajador = new Trabajador(
                        datos[0],                       // Nombre
                        datos[1],                       // Profesion
                        Integer.parseInt(datos[2]),     // Edad / Convierte el texto en numero
                        datos[3],                       // Direccion
                        Double.parseDouble(datos[4])    // Sueldo / Convierte el texto en numero
                );

                // Aca lo agrego al ArrayList
                trabajadores.add(trabajador);
            }

        } catch (Exception e) {

            // Esto captura errores
            System.out.println("Error: " + e.getMessage());

        }

        return trabajadores;
    }

    public void buscarPorProfesion(ArrayList<Trabajador> trabajadores, String profesion) {
        System.out.println("Busqueda por Profesion: " + profesion);
        for (Trabajador trabajador : trabajadores) {
            if (trabajador.getProfesion().contains(profesion)) {
                System.out.println(trabajador);
            }
        }
    }

    public void buscarPorNombre(ArrayList<Trabajador> trabajadores, String nombre) {
        System.out.println("Busqueda por Nombres: " +nombre);
        for (Trabajador trabajador : trabajadores) {
            if (trabajador.getNombre().contains(nombre)) {
                System.out.println(trabajador);
            }
        }
    }

    public void buscarPorSueldo(ArrayList<Trabajador> trabajadores, double sueldo, String tipoBusqueda) {
        System.out.println("Busqueda por Sueldo: " + sueldo + " | tipo de busqueda: " + tipoBusqueda);
        for (Trabajador trabajador : trabajadores) {

            if(tipoBusqueda == "mayor")
            {
                if (trabajador.getSueldo() > sueldo) {
                    System.out.println(trabajador);
                }
            }
            else if(tipoBusqueda == "menor")
            {
                if (trabajador.getSueldo() < sueldo) {
                    System.out.println(trabajador);
                }
            }
            else
            {
                if (trabajador.getSueldo() == sueldo) {
                        System.out.println(trabajador);
                }
            }

        }
    }

}







