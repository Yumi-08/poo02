package poo_p2;

public class Objeto_animal {

	public static void main(String[] args) {

		Animal Animal1 = new Animal();
		Animal Animal2 = new Animal();
		Animal Animal3 = new Animal();
		Animal Animal4 = new Animal();
		Animal Animal5 = new Animal();

		Animal1.setTipo("vaca");
		Animal1.setRaca("Holandesa");
		Animal1.setGenero("femea");
		Animal1.setQuantidades(2);

		Animal2.setTipo("cabrito");
		Animal2.setRaca("Moxotó:");
		Animal2.setGenero("femea");
		Animal2.setQuantidades(1);

		Animal3.setTipo("cachorro");
		Animal3.setRaca("Husky");
		Animal3.setGenero("macho");
		Animal3.setQuantidades(1);

		Animal4.setTipo("coelho");
		Animal4.setRaca("polonês");
		Animal4.setGenero("femea");
		Animal4.setQuantidades(3);

		Animal5.setTipo("galinha/pintinho");
		Animal5.setRaca("Sedosa");
		Animal5.setGenero("femea");
		Animal5.setQuantidades(2);

		System.out.println("----- ANIMAL 1 -----");
		System.out.println(Animal1.getTipo());
		System.out.println(Animal1.getRaca());
		System.out.println(Animal1.getGenero());
		System.out.println(Animal1.getQuantidades());
		System.out.println(Animal1.andar());

		System.out.println("----- ANIMAL 2 -----");
		System.out.println(Animal2.getTipo());
		System.out.println(Animal2.getRaca());
		System.out.println(Animal2.getGenero());
		System.out.println(Animal2.getQuantidades());
		System.out.println(Animal2.comer());

		System.out.println("----- ANIMAL 3 -----");
		System.out.println(Animal3.getTipo());
		System.out.println(Animal3.getRaca());
		System.out.println(Animal3.getGenero());
		System.out.println(Animal3.getQuantidades());
		System.out.println(Animal3.correr());

		System.out.println("----- ANIMAL 4 -----");
		System.out.println(Animal4.getTipo());
		System.out.println(Animal4.getRaca());
		System.out.println(Animal4.getGenero());
		System.out.println(Animal4.getQuantidades());
		System.out.println(Animal4.pular());

		System.out.println("----- ANIMAL 5 -----");
		System.out.println(Animal5.getTipo());
		System.out.println(Animal5.getRaca());
		System.out.println(Animal5.getGenero());
		System.out.println(Animal5.getQuantidades());
		System.out.println(Animal5.ciscar());
	}

}
