package br.com.fiapride.model;

public class veiculos {

	private String individuo;
	private String placa;
	private double gasolina;
	
	public void adicionarGasolina(double adicao) {
		if (adicao < 0) {
			System.out.println("Não é possível adicionar adicoes negativas");
			return;
		} else if (adicao == 0) {
			System.out.println("Nada a adicionar");
			return;
		}
		this.gasolina += adicao;
		System.out.println("Gasolina adicionada: " + this.gasolina);
	}

	public void gastarGasolina(double gasto) {
		if (gasto > gasolina) {
			System.out.println("Sua gasolina acabou");
			return;
		} else if (gasto == gasolina) {
			System.out.println("Você não gastou gasolina");
			return;
		}
		this.gasolina -= gasto;
	}
	
	public veiculos(String individuo, String placa) {
		this.setIndividuo(individuo);
		this.setPlaca(placa);
		this.setValor(0);
	}
	
	public double getGasolina() {
		return this.gasolina;
	}

	private void setValor(double valor) {
		if (valor >= 0) {
			this.gasolina = valor;
		} else {
			System.out.println("Erro de Segurança: não é possível, não há gasolina!");
			return;
		}
	}
	public String getIndividuo() {
		return this.individuo;
	}
	private void setIndividuo(String individuo) {
		this.individuo = individuo;
	}

	public String getPlaca() {
		return this.placa;
	}

	private void setPlaca(String placa) {
			this.placa = placa;
	}
	
}


