
package ejercicio_parcial;

import java.util.Scanner;

public class EJERCICIO2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int numero,dad,pro,des,tot;
        String nom = null;
        System.out.print("INGRESE UN NUMERO : ");
        numero = sc.nextInt();
        if(numero == 1)
        {
            System.out.print("ingrese nombre ");
            nom = sc.next();
            System.out.print("ingrese edad");
            dad = sc.nextInt();
            System.out.println("");
            System.out.println("nombre "+nom);
            System.out.println("edad "+dad);
        }
        if(numero == 2)
        {
            System.out.print("ingrese el precio de un producto ");
            pro = sc.nextInt();
           des = (int) (pro * 0.30);
            tot=pro-des;
            System.out.println("valor final "+tot);
        }
        
    }
    }
    
