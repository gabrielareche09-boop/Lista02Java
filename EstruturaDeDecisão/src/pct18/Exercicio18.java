package pct18;

import java.util.Scanner;

public class Exercicio18 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num, num2;
		
		System.out.println("Digite o primeiro número: ");
		num = sc.nextInt();
		System.out.println("Digite o segundo número ");
		num2 = sc.nextInt();
		
		if (num > num2) {
			System.out.println("O número \n" + num + "é maior que \n " + num2);
	   } else if (num < num2) {
		   System.out.println("O número \n"+ num + "é menor que \n" + num2);
	   } else if (num == num2) {
		   System.out.println("Os números \n" + num + "e" + num2 + "são iguais");
	   }
   }

}
