package pct25;

import java.util.Scanner;

public class Exercicio25 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); {
			int num;
			
			System.out.println("Digite um número: ");
			num = sc.nextInt();
			
			if (num != 0) {
				System.out.println("Número diferente de zero");
			} else {
				System.out.println("Número igual a zero");
			}
			
		}
	}

}
