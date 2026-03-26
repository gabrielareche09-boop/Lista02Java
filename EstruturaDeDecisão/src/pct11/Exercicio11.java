package pct11;

import java.util.Scanner;

public class Exercicio11 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número");
		num = sc.nextInt();
		
		if (num <= 10) {
			System.out.println("Pequeno");
		} else if (num >= 50 ){
			System.out.println("Grande");
		}else if (num > 10 && num < 50) {
			System.out.println("Médio");
		}
	}

}
