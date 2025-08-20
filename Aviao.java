package poo_p2;

public class Aviao {

	String cor;
	int rodas;
	String marca;
	String combustivel;
	String companhia;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public int getRodas() {
		return rodas;
	}

	public void setRodas(int rodas) {
		this.rodas = rodas;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getCombustivel() {
		return combustivel;
	}

	public void setCombustivel(String combustivel) {
		this.combustivel = combustivel;
	}

	public String getCompanhia() {
		return companhia;
	}

	public void setCompanhia(String companhia) {
		this.companhia = companhia;
	}

	public String acelerar() {
		return "Acelerando";
	}

	public String estacionar() {
		return "estacionar";
	}

	public String acionarTurbinas() {
		return "voar";
	}

}