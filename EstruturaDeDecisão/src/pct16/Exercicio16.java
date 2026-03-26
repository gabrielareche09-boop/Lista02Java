package pct16;

import java.util.Scanner;

public class Exercicio16 {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int num;
		
		System.out.println("Digite um número");
		num = sc.nextInt();
		
		if (num > 0) {
			System.out.println("O número é positivo");
			if (num > 50) {
				System.out.println("O número é maior que 50");
			}
		} else {
			System.out.println("O número não é positivo nem maior que 50");
			}
		}

	}


