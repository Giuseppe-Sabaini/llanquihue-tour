package model;

/**
 * Representa a un trabajador dentro del sistema almacenando su informacion
 * Personal como su nombre, Profesional y el Sueldo que recibe
 *
 * @author Giuseppe Sabaini
 * @version 1.0
 */
public class Trabajador {

    //Aca se Crean los atributos
    private String nombre;
    private String profesion;
    private int edad;
    private String direccion;
    private double sueldo;

    //Este es un constructor con parametros
    public Trabajador(String nombre, String profesion, int edad, String direccion, double sueldo) {
        this.nombre = nombre;
        this.profesion = profesion;
        this.edad = edad;
        this.direccion = direccion;
        this.sueldo = sueldo;
    }

    //Get y set / accesor y mutador
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfecion(String profecion) {
        this.profesion = profecion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Profesion: " + profesion + " | Edad: " + edad + " | Dirección: " + direccion + " | Sueldo: " + sueldo;
    }
}
