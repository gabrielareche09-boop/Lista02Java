package pct23;

import java.util.Scanner;

public class Exercicio23 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	   int num;
	   
	   System.out.println("Qual é a sua idade?");
	   num = sc.nextInt();
	   
	   if (num > 60 && num < 10) {
		   System.out.println("Pode usar atendimento prioritário");
	   } else {
		   System.out.println("Não pode usar o atendimento prioritário");
	   }
	}

}
