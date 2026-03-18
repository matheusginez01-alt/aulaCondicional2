package aulaCondicional2;

import java.util.Scanner;

public class Desafio06 {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		String senha, cpf;
		double saldototal = 1000;

		System.out.println("Ditgite seu cpf: ");
		cpf = ler.nextLine();
		System.out.println("digite sua senha: ");
		senha = ler.nextLine();

		if (cpf.equals("123456789") && senha.equals("senha")) {
			System.out.println("Conta de usuário encontrada!");
			System.out.println("Digite o valor do saque: ");
			double saldo = ler.nextDouble();
			if (saldo <= saldototal) {
				double total = saldototal - saldo;
				System.out.println("Seu saldo é:" + total);
			} else {
				System.out.println("Saldo insuficiente!");
				System.out.println("Saldo atual: "+saldototal);
			}

		}else {
			System.out.println("Senha ou CPF inválidos!");
		}
		ler.close();
	}
}