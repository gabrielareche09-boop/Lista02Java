package pct17;

import java.util.Scanner;

public class Exercicio17 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número");
		num = sc.nextInt();
		
		if (num >= 18) {
			System.out.println("O número é maior ou igual a 18");
			if (num > 60) {
				System.out.println("O número é maior que 60");
			}
			
		}else {
			System.out.println(" O número é menor que 18");
		}

	}

}
