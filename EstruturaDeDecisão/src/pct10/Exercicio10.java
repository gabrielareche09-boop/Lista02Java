package pct10;

import java.util.Scanner;

public class Exercicio10 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite sua nota: ");
		num = sc.nextInt();
		
		if (num >= 7) {
			System.out.println("APROVADO");
		} else {
			System.out.println("REPROVADO");
		}
		
		
	}

}
