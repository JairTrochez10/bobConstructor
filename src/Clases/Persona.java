package Clases;

public class Persona {
    String nombre;
    int edad;
    String comida;
    public Persona(String n, int e, String c) {
        this.nombre = n;
        this.edad = e;
        this.comida = c;
    }
    //metodo para mostrar la infirmacion

    public void mostrarInfo(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        alimentacion();
    }
    //metodo para modtrar la informacioon
    public void alimentacion(){
        System.out.println("le gusta comer "+this.comida+".");
    }

}
