package pct20;

import java.util.Scanner;

public class Exercicio20 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Informe sua idade: ");
		num = sc.nextInt();
		
		if (num >= 18) {
			System.out.println("Você é maior de idade");
			if (num >= 65) {
				System.out.println("Você pode se aposentar");
			} else {
				System.out.println("Você não pode se aposentar");
			}
		}
	}

}
