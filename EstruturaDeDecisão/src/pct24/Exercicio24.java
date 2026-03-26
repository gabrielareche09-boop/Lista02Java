package pct24;

import java.util.Scanner;

public class Exercicio24 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in); {
	    int num;
			
	      System.out.println("Digite um número");
			num = sc.nextInt();
			
			if (num == 10 || num == 20) {
				System.out.println("O número é especial");
			} else {
				System.out.println("Não é um número especial");
			}
		}
	}

}
