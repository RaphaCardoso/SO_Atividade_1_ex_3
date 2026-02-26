package view;

import java.util.Arrays;
import java.util.Scanner;

import controller.VetorController;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		VetorController vt = new VetorController();

		int tamanho = vt.receberTamanhoVetor();
		int [] vetor = new int[tamanho];
		
		System.out.println("Seu vetor foi Criado!");
		
		vt.popularVetor(vetor);
		
		vt.analisarVetor(vetor);
		
	}

}
