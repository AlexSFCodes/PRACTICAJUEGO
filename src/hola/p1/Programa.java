package hola.p1;
import hola.p2.Juego;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Boolean seguir= true;
        Scanner sc = new Scanner(System.in);
        List<Juego> juegos = new ArrayList<>();
        int contadorJuego=0;
        while (seguir!=false){
            System.out.println("--Appstore--");
            System.out.println("1. Ingresar juego");
            System.out.println("2. Ver juegos");
            System.out.println("3. Comprar juegos");
            System.out.println("4. Salir");
            int opc = sc.nextInt();
            switch (opc){
                case 1:
                    juegos.add(new Juego());
                    System.out.println("Cual es el nombre del juego");
                    sc.nextLine();
                    juegos.get(contadorJuego).setNombre(sc.nextLine());
                    System.out.println("Cual es la categoria del juego");
                    juegos.get(contadorJuego).seleccionDeCategoria(sc);
                    System.out.println("Tamaño de el juego (en kilobytes)");
                    juegos.get(contadorJuego).setTamaño(sc.nextDouble());
                    System.out.println("Licencias disponibles del juego");
                    juegos.get(contadorJuego).setLicenciasDisponibles(sc.nextInt());
                    System.out.println("Ingrese el precio del juego");
                    juegos.get(contadorJuego).setPrecio(sc.nextDouble());
                    contadorJuego++;
                    break;
                case 2:
                    for (int i =0 ; i<contadorJuego ; i++){
                        System.out.println("---------------------");
                        System.out.println("Nombre "+juegos.get(i).getNombre());
                        System.out.println("Categoria: ");
                        juegos.get(i).obtenerCategoria();
                        System.out.println("Tamaño en kilobytes "+ juegos.get(i).getTamaño());
                        System.out.println("Licencias disponibles "+ juegos.get(i).getLicenciasDisponibles());
                        System.out.println("Licencias vendidas "+juegos.get(i).getLicenciasVendidas());
                        System.out.println("Precio "+ juegos.get(i).getPrecio());
                    }
                    break;
                case 3:
                    int continuar = 1;
                    int contadorACCION=0;
                    int contadorDEPORTE=0;
                    int contadorROMPECABEZAS=0;
                    double totalpedido=0;
                    sc.nextLine();
                    while (continuar == 1) {

                        System.out.println("Que juego desea comprar?");

                        String nombrebuscar = sc.nextLine();
                        for (int i =0 ; i<contadorJuego ; i++){
                            if (juegos.get(i).getNombre().equals(nombrebuscar)){
                                System.out.println("Ingrese la cantidad de licencias q va a comprar");
                                int cantidadcomprada= sc.nextInt();
                                juegos.get(i).setLicenciasVendidas(juegos.get(i).getLicenciasDisponibles()-cantidadcomprada);
                                totalpedido= totalpedido+juegos.get(i).getPrecio()*cantidadcomprada;
                                switch (juegos.get(i).getCategoria()){
                                    case 1:
                                        contadorACCION = cantidadcomprada+contadorACCION;
                                        break;
                                    case 2:
                                        contadorDEPORTE = cantidadcomprada+contadorDEPORTE;
                                        break;
                                    case 3:
                                        contadorROMPECABEZAS = cantidadcomprada+contadorROMPECABEZAS;
                                        break;
                                }
                            }
                        }
                        System.out.println("Usted lleva comprando: ");
                        System.out.println("Juegos de Accion "+ contadorACCION + " Licencicias");
                        System.out.println("Juegos de Deporte "+ contadorDEPORTE + " Licencicias");
                        System.out.println("Juegos de Rompecabezas "+ contadorROMPECABEZAS + " Licencicias");
                        System.out.println("Desea comprar otro juego s si n no");
                        sc.nextLine();
                        String siono= sc.nextLine();
                        if (siono.equals("n") ){
                            continuar=2;
                        }
                        System.out.println("Su total a pagar es de "+ totalpedido);

                    }
                    break;
                case 4:
                    seguir= false;
                    break;
                default:

                    break;
            }
        }
    }
}