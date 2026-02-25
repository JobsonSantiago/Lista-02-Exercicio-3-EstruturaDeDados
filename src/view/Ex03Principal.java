package view;
import controller.Ex03Controller;
import javax.swing.JOptionPane;

public class Ex03Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int tamanho = 0;
		while(tamanho <= 0) {
			tamanho = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o tamanho do vetor:"));
		}
		int [] vet = new int[tamanho];
		for(int i = 0; i<tamanho; i++) {
			vet[i] = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o valor da posição "+i+" no vetor:"));
			while(vet[i]<=0) {
				vet[i] = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o valor da posição "+i+" no vetor:"));
			}
		}
		Ex03Controller ex = new Ex03Controller();
		System.out.println("Quantidade de pares: "+ex.qtdPares(vet, vet.length));
	}

}
