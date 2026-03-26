package pct03;

import java.util.Scanner;

public class Exercicio03 {
	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número:");
		num = sc.nextInt();
		
		if (num < 100) {
		System.out.println("O número é menor que 100");
		} else {
			System.out.println("O número é maior que 100");
		}
		}
	}
