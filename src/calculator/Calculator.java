
package calculator;

import java.util.Scanner;


public class Calculator {

        public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
        
        System.out.println("Ingresa la base:");
        int a = sc.nextInt();
        
        System.out.println("Ingresa la altura:");
        int b = sc.nextInt();
        
        Triangulo res= new Triangulo();
        
        System.out.println("El area del triangulo  es: "+res.calcular(a, b)+".");
    }
    
}
