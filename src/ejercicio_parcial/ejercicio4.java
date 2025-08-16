
package ejercicio_parcial;

import java.util.Scanner;


public class ejercicio4 {


    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        double costo,descuento,precioFinal;
        System.out.println("== EJERCICIO 4 ==");
        System.out.print("Ingrese el costo de los medicamentos: Q");
        costo = sc.nextDouble();
            
        descuento = costo * 0.10;
        precioFinal = costo - descuento;
            
        System.out.printf("Descuento 10%: ", descuento);
        System.out.printf("Precio final : ", precioFinal);
    }
    
}
