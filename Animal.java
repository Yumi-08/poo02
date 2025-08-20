package poo_p2;

public class Animal {
	String genero;
	int quantidades;
	String raca;
	String tipo;

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public int getQuantidades() {
		return quantidades;
	}

	public void setQuantidades(int quantidades) {
		this.quantidades = quantidades;
	}

	public String getRaca() {
		return raca;
	}

	public void setRaca(String raca) {
		this.raca = raca;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String andar() {
		return "Andando";
	}

	public String correr() {
		return "correndo";
	}

	public String comer() {
		return "comendo";
	}
	public String ciscar() {
		return "ciscando";
	}
	public String pular() {
		return "pulando";
	}
}
