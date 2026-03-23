package view;

import model.PilhaInt;

public class Principal {

	public static void main(String[] args) {
		// Importando os métodos da classe PilhaInt
		PilhaInt metodo = new PilhaInt();
		
		int num;
		
		for(int cont=0; cont<10; cont++) {
			num = (int)(Math.random()*100+1);
			System.out.print(num+" ");
			metodo.push(num);
		}
		
		System.out.println("\n\nO maior número desta pilha é: "+metodo.max());
		
	}

}
