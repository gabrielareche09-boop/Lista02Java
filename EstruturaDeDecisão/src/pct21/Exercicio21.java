package pct21;

import java.util.Scanner;

public class Exercicio21 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Informe sua idade: ");
		num = sc.nextInt();
		
		if (num > 18 && num < 70) {
			System.out.println("Você pode tirar sua carteira");
		} else {
			System.out.println("Não pode tirar carteira");
		}
	}

}
