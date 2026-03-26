package pct19;

import java.util.Scanner;

public class Exercicio19 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Informe sua nota: ");
		num = sc.nextInt();
		
		if (num >= 7) {
			System.out.println("APROVADO");
			 if (num >= 9) {
				 System.out.println("EXCELENTE");
			 }
		} 
	}
	

}
