package org.example;

public class Meteo {

    private final double temperatura;
    private final double velocidadViento;
    private Estado estado;


    public Meteo(double temperatura, double velocidadViento, Estado estado) {
        this.temperatura = temperatura;
        this.velocidadViento = velocidadViento;
        this.estado = estado;
    }


    public double getTemperatura() {
        return temperatura;
    }

    public double getVelocidadViento() {
        return velocidadViento;
    }

    public Estado getEstado() {
        return estado;
    }
    public String toString() {
        return "Meteo" +
                "temp=" + temperatura + "°C" +
                " viento=" + velocidadViento + "km/h" +
                " estado=" + estado ;

    }
}