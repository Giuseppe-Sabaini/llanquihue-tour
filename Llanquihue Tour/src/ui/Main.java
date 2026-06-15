package ui;
/**
 * Esta es la Clase principal donde se ejecutaran los datos.
 * Se encarga de inicializar el gestor de datos, cargar la lista de trabajadores
 * desde el archivo y realizar pruebas de impresión y búsqueda en consola.
 *
 * @author Giuseppe Sabaini
 * @version 1.0
 */

import data.GestorDatos;
import model.Trabajador;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();
        ArrayList<Trabajador> trabajador = GestorDatos.trabajador();// Obtengo la lista de datos de trabajador


        for (Trabajador t : trabajador) { //Esto recorre la lista /for-each
            System.out.println("");// Salto de linea
            System.out.println("------- TRABAJADOR -------");
            System.out.println(t); // Imprime en consola el trabajador
            System.out.println("");// Salto de linea
        }

        gestor.buscarPorNombre(trabajador,"Jerrie");
        System.out.println("---------------------------------------------");
        gestor.buscarPorSueldo(trabajador, 42000,"menor");
        System.out.println("---------------------------------------------");
        gestor.buscarPorProfesion(trabajador, "Operador Local");




    }

}