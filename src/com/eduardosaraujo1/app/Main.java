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
	}
	
	public static void exercicio1() {
		Scanner scan = new Scanner(System.in);
		
		// Eu poderia usar um método com 12 ifs, mas a vontade de usar hashes falou mais rápido
		HashMap<Integer, String> monthMap = new HashMap<Integer, String>();
		//monthMap.
		
		int num;
		
		do {
			num = scan.nextInt();
			
			
		} while (num != 0);
	}

}
