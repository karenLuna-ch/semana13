/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana13;
import java.util.Scanner;

/**
 *
 * @author Karen
 */
public class Semana13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
      double C1,C2,C3;
      System.out.println("ingrese precio de Compra 1");
      C1=sc.nextDouble();
      System.out.println("ingrese precio de Compra 2");
      C2=sc.nextDouble();
      System.out.println("ingrese precio de Compra 3");
      C3=sc.nextDouble();
      mostrarCompras(C1,C2,C3);
      double totalCompra = total(C1,C2,C3);
        System.out.println("El total de la compra es: " + totalCompra);
    }
    static void mostrarCompras(double C1, double C2, double C3){
    System.out.println(C1);
    System.out.println(C2);
    System.out.println(C3);}
    static double total(double C1, double C2, double C3){
    return (C1+C2+C3);
}
}


