package com.eduardosaraujo1.app;

import java.util.Scanner;
import java.util.HashMap;

public class Main {

	public static void main(String[] args) {
		/*
		1. Implemente um programa que recebe repetidamente um número de 1 a 12, enquanto
		esse número for diferente de 0 (zero), e imprime o mês correspondente. Quando o
		número estiver fora do intervalo permitido, a mensagem “mês inválido” deverá ser
		exibida.
		2. Faça um programa que receba a idade de 10 pessoas e que calcule e mostre a
		quantidade de pessoas com idade maior ou igual a 18 anos. Obrigatório o uso da
		estrutura for.
		*/
		Scanner scan = new Scanner(System.in);
		exercicio1(scan);
		exercicio2(scan);
		scan.close();
	}
	
	public static void exercicio1(Scanner scan) {
		MonthParser monthParser = new MonthParser(); 
		
		int num;
		
		do {
			System.out.print("Digite o número de um mês: ");
			num = scan.nextInt();
			
			if (num > 0 && num <= 12) {
				System.out.println(monthParser.monthNumberToName(num));
			}
		} while (num != 0);
	}
	
	public static void exercicio2(Scanner scan) {
		int qtdeMaiorIdade = 0;
		
		for (int i = 0; i < 10; ++i) {
			System.out.print("Digite a idade da " + (i+1) + "ᵃ pessoa: ");
			
			if (scan.nextInt() >= 18) {
				++qtdeMaiorIdade;
			}
		}
		
		System.out.println("Quantidade de pessoas maiores de idade: " + qtdeMaiorIdade);
	}

}
