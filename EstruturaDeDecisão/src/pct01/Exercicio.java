package pct01;

import java.util.Scanner;

public class Exercicio {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Digite um número?");
        num = sc.nextInt();
        
        if (num >= 20) {
        	System.out.println("O número é maior que 20");
        } else {
        	System.out.println("O número é menor que 20");
        }
	}
}
