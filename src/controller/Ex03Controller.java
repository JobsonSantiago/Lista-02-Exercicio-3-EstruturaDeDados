package controller;

public class Ex03Controller {

	public Ex03Controller() {
		// TODO Auto-generated constructor stub
		super();
	}

	public int qtdPares(int[] vet, int tamanho) {
		int qtd = 0;
		if (tamanho == 0) {
			return 0;
		} 
		else {
			if (vet[tamanho - 1] % 2 == 0) {
				qtd++;
				return qtd + qtdPares(vet, tamanho - 1);
			}
			return qtdPares(vet, tamanho - 1);
		}
	}

}
