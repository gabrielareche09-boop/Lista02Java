package pct05;

import java.util.Scanner;

public class Exercicio05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;

		System.out.println("Digite a temperatura: ");
		num = sc.nextInt();

		if (num > 30) {
			System.out.println("A temperatura é maior que 30 graus");
		} else {
			System.out.println("A temperatura é menor que 30 graus");
		}

	}

}
