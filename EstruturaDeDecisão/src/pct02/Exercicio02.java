package pct02;

import java.util.Scanner;

public class Exercicio02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número");
		num = sc.nextInt();
		
		if (num==0) {
			System.out.println("O número é igual a zero");
		} else {
			System.out.println("O número não é igual a zero");
		}
	}

}
