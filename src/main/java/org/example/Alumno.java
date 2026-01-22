package org.example;

public class Alumno {
    private final String nombre;
    private final String apellidos;
    private final String nia;




    public Alumno(String nombre, String apellidos, String nia) {
        this.apellidos = apellidos;
        this.nia=nia;
        this.nombre=nombre;



    }
    public String getNia() {
        return nia;
    }



    public String getApellidos() {
        return apellidos;
    }

    public String getNombre() {
        return nombre;
    }
    @Override
    public String toString() {
        return "Alumno{" +
                "nia='" + nia + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                '}';
    }

}