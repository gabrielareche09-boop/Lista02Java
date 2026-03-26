package pct22;

import java.util.Scanner;

public class Exercicio22 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); {
			int num1, num2;
			
			System.out.println("Informe sua nota: ");
			num1 = sc.nextInt();
			System.out.println("informe sua frequência");
			num2 = sc.nextInt();
			
			if (num1 >= 6 && num2 >= 75) {
				System.out.println("Aprovado");
			} else {
				System.out.println("Reprovado");
			}
		}
	}

}
