package pct04;

import java.util.Scanner;

public class Exercicio04 {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int num;
		
		System.out.println("Qual é a sua idade?");
		num = sc.nextInt();
		
		if (num >= 60) {
			System.out.println("Sua idade é maior ou igual a 60 anos");
		} else {
			System.out.println("Sua idade é menor que 60 anos");
		}
		
	}


}
