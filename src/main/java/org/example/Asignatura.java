package org.example;

public class Asignatura{
    private  final String codigo;
    private final String nombre;




    public Asignatura(String codigo, String nombre){
        this.nombre=nombre;
        this.codigo=codigo;




    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }
    @Override
    public String toString() {
        return "Asignatura{" +
                "codigo='" + codigo + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }

}