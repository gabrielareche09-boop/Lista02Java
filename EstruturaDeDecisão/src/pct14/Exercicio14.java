package pct14;

import java.util.Scanner;

public class Exercicio14 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num; 
		
		System.out.println("Digite sua nota: ");
		num = sc.nextInt();
		
		if (num >= 7) {
			System.out.println("Aprovado");
		} else if (num > 5 && num < 6) {
			System.out.println("Recuperação ");
		} else if (num < 5) {
			System.out.println("Reprovado ");
		}
		
	}

}
