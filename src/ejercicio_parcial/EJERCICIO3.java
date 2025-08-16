
package ejercicio_parcial;

import java.util.Scanner;

public class EJERCICIO3 {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, cont1 = 0, cont2 = 0;
        double sueldo, total = 0;
        
        System.out.print("Cantidad de empleados: ");
        n = sc.nextInt();
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Sueldo del empleado " + i + ": Q");
            sueldo = sc.nextDouble();
            
            if (sueldo >= 100 && sueldo <= 300)
            {
                cont1++;
            }
            if (sueldo > 300) 
            {
                    cont2++;
            }
            
            total += sueldo;
        }
        System.out.println(" ");
        System.out.println("Entre Q100 y Q300: " + cont1);
        System.out.println("Más de Q300: " + cont2);
        System.out.println("Total en sueldos: Q" + total);
    }
    
}
