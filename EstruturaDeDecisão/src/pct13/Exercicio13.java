package pct13;

import java.util.Scanner;

public class Exercicio13 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número: ");
         num = sc.nextInt();
         
         if (num < 0) {
        	 System.out.println("O número é negativo");
         } else if (num == 0) {
        	 System.out.println("O número é igual a zero");
         }else if (num > 0) {
        	 System.out.println("O número é positivo");
         }
	}

}
