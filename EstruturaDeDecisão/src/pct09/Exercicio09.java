package pct09;

import java.util.Scanner;

public class Exercicio09 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num1;
		int num2;
		
		System.out.println("Digite o primeiro número");
		num1 = sc.nextInt();
		System.out.println("Digite o segundo número");
		num2 = sc.nextInt();
		
		if (num1 > num2) {
			System.out.println("O número maior é " + num1);
		} else {
			System.out.println("O número maior é " + num2);
		}
	}

}
