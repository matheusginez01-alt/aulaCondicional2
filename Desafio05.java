package aulaCondicional2;

import java.util.Scanner;

public class Desafio05 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		Double numero1, numero2, numero3;
		
		System.out.println("Digite o primeiro número :");
		numero1 = ler.nextDouble();
		System.out.println("Digite o segundo número :");
		numero2 = ler.nextDouble();
		System.out.println("Digite o terceiro número :");
		numero3 = ler.nextDouble();
		
		if (numero1 > numero2 && numero3 < numero1) {
			System.out.println("O número: "+ numero1 +" é o maior!");
		}else if (numero2 > numero1 && numero3 < numero2) {
			System.out.println("O número: "+ numero2 +" é o maior!");
		}else if (numero3 > numero2 && numero1 < numero3){
			System.out.println("O número: "+ numero3 +" é o maior!");
		}else {
			System.out.println("Todos os números são iguais!");
		}
		ler.close();
	}

}
