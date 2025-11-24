package hola.p2;

import java.util.Scanner;

public class Juego {
    /**Atributos de la clase*/
    private String nombre;
    private int categoria;
    private double tamaño; //kilobytes
    private double precio;
    private int licenciasDisponibles;
    private int licenciasVendidas;

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    /**Metodos de java */


    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = nombre;}
    public int getLicenciasDisponibles() {return licenciasDisponibles;}
    public void setLicenciasDisponibles(int licenciasDisponibles) {this.licenciasDisponibles = licenciasDisponibles;}
    public double getTamaño() {return tamaño;}
    public void setTamaño(double tamaño) {this.tamaño = tamaño;}
    public double getPrecio() {return precio;}
    public void setPrecio(double precio) {this.precio = precio;}
    public int getLicenciasVendidas() {return licenciasVendidas;}
    public void setLicenciasVendidas(int licenciasVendidas) {this.licenciasVendidas = licenciasVendidas;}

    /**Metodos del programador */
    public void seleccionDeCategoria(Scanner sc){
        System.out.println("Que categoria es 1. Accion 2. Deportes 3. Rompecabezas");
        categoria = sc.nextInt();
    }
    public void obtenerCategoria(){
        switch (categoria){
            case 1:
                System.out.println( "ACCION");
                break;
            case 2:
                System.out.println("Deportes");
                break;
            case 3:
                System.out.println("Rompecabezas");
                break;
        }

    }
}

