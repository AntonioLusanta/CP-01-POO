package br.com.fiapride.main;
import br.com.fiapride.model.veiculos;

public class principal {
	public static void main(String[] args) {
		veiculos veiculo1 = new veiculos("Carlos", "ABC-1234");
		System.out.println("Adicionando gasolina: " + veiculo1.getGasolina());
		veiculo1.adicionarGasolina(100.0);
		
		System.out.println("\n--- Dados do Veículo---");
		
		System.out.println("Dono do veículo: " + veiculo1.getIndividuo() + "/ Placa:	" + veiculo1.getPlaca() + "/ Gasolina: " + veiculo1.getGasolina() + "L");
	}
}
