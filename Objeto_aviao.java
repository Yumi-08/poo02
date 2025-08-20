package poo_p2;

public class Objeto_aviao {
public static void main(String[] args) {
		
		Aviao Aviao1 = new Aviao();
		Aviao Aviao2 = new Aviao();
		
		
		Aviao1.setCor("branco");
		Aviao1.setRodas (3);
		Aviao1.setMarca("Embraer");
		Aviao1.setCombustivel("gasolina");
		Aviao1.setCompanhia ("Azul");
		
		Aviao2.setCor("cinza");
		Aviao2.setRodas (3);
		Aviao2.setMarca("Embraer");
		Aviao2.setCombustivel("gasolina");
		Aviao2.setCompanhia ("Latam");
		
		System.out.println("----- AVIAO 1 -----");
		System.out.println(Aviao1.getCor());
		System.out.println(Aviao1.getRodas());
		System.out.println(Aviao1.getMarca());
		System.out.println(Aviao1.getCombustivel());
		System.out.println(Aviao1.getCompanhia());
		System.out.println(Aviao1.acelerar());

		System.out.println("----- AVIAO 2 -----");
		System.out.println(Aviao2.getCor());
		System.out.println(Aviao2.getRodas());
		System.out.println(Aviao2.getMarca());
		System.out.println(Aviao2.getCombustivel());
		System.out.println(Aviao2.getCompanhia());
		System.out.println(Aviao2.acionarTurbinas());

	}

}
