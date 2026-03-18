package aulaCondicional2;

import java.util.Scanner;

public class Desafio04 {

	public static void main(String[] args) {
		
		Scanner ler = new Scanner(System.in);
		double lado1, lado2, lado3;
		
		System.out.println("Digite a medida do lado 1: ");
		lado1 = ler.nextDouble();
		System.out.println("Digite a medida do lado 2: ");
		lado2 = ler.nextDouble();
		System.out.println("Digite a medida do lado 3: ");
		lado3 = ler.nextDouble();
		
		if (lado1 == lado2 && lado1 == lado3) {
			System.out.println("O triângulo é equilátero!");
		} else if (lado1 == lado2 && lado1 != lado3 && lado2 != lado3 || lado3 == lado2 && lado3 != lado1 && lado2 != lado3) {
			System.out.println("O triângulo é isósceles!");
		} else {
			System.out.println("O triângulo é escaleno!");
		}
		ler.close();
	}

}
