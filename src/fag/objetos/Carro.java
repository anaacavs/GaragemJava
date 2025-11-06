package fag.objetos;

public class Carro {
	
	private String modelo;
	private String cor;



	public Carro () {
	
	}

	public Carro (String modelo, String cor) {
	setModelo(modelo);
	setCor(cor);
}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		if (modelo != null && !modelo.isBlank()) {
			this.modelo = modelo;
		}
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		if (cor != null && !cor.isBlank()) {
			this.cor = cor;
		}
	}


	public void mostrarDetalhes() {
		System.out.printf("Modelo: %s. Cor: %s", modelo, cor);
	}

}
