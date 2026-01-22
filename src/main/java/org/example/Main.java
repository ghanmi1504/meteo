package org.example;
import com.google.gson.Gson;
import net.datafaker.Faker;
   import java.util.Locale;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();

Faker  faker =new Faker(new Locale("es"));
Alumno[] alumnos =new Alumno[20];
int start= 9_000_000;
for (int i=0;i<20;i++) {
    String nia= String.valueOf( start+1);
   String name= faker.name().firstName();
String apellido=faker.name().lastName();
alumnos[i]=new Alumno(nia,name,apellido);
System.out.println(alumnos[i]);
}

        String jsonAlumno =gson.toJson(alumnos[2]);

start =1000;
Asignatura[]asignaturas = new Asignatura[20];
        for (int i = 0; i < 20; i++) {
            String codigo = String.valueOf(start+i);
String nombre= faker.book().title();
            asignaturas[i]=new Asignatura(codigo, nombre);
            System.out.println(asignaturas[i]);
        }
        Alumno alumnoimportado=gson.fromJson(jsonAlumno,Alumno.class);
        System.out.println(alumnoimportado);
    }
}


