package pct12;
 
import java.util.Scanner;

public class Exercicio12 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
		System.out.println("Informa sua idade");
		num = sc.nextInt();
		
		if (num <= 12) {
			System.out.println("Criança");
		} else if (num <= 13 && num <= 17) {
			System.out.println("Adolescente");
		} else if (num >= 18){
			System.out.println("Adulto");
		}
	}


}
