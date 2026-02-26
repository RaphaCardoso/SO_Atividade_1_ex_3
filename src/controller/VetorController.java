package controller;

import java.util.Scanner;

public class VetorController {

	public VetorController() {
		super();	
	}
	
	
	public int receberTamanhoVetor() {
		Scanner sc = new Scanner(System.in);
		
		int tamanho = 101;
		
		do {
		System.out.println("Digite o tamanho desejado no Vetor: [Limite 100]");
		tamanho = sc.nextInt();
		
		} while(tamanho > 100 || tamanho < 0);
		
		
		return tamanho;
	}
	
	public void popularVetor(int[] vetor) {
		Scanner sc = new Scanner(System.in);
	
		for(int i = 0; i < vetor.length; i++) {
			System.out.printf("Escreva o valor do %s º termo do seu vetor: ", i+1);
			vetor[i] = sc.nextInt(); 
		}
	
	}
	
	public void mostrarVetor(int[] vetor) {
		for (int s : vetor) {
			System.out.println(s);
		}
	}
	
	public void analisarVetor(int[] vetor) {
		for (int num : vetor) {
				int verificarImpar = num % 2;
				if(verificarImpar == 0) {
					analisarNumPar(num);
				} else {
					System.out.println("");
					System.out.printf("%s este número é ímpar.", num);
				}
		}
	}

	public void analisarNumPar(int num) {
	
		int validarMultiplo = num % 10;
		
		if(validarMultiplo == 0 ) {
			System.out.println("");
			System.out.printf("%s este número é par e múltiplo de 10.", num);
		}
			
	}
}
