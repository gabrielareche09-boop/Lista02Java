package pct08;


import java.util.Scanner; 

public class Exercicio08 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int num;
	
	System.out.println("Digite um número: ");
     num = sc.nextInt();
     
     if (num < 0) {
    	 System.out.println("O número é menor que 0");
     } else {
    	 System.out.println("O número é maior que 0");
     }
	}

}
