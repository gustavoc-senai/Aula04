package aula04;

public class ObjetoCadeira {
	public static void main(String[] args) {
		
	Cadeira cadeira1 = new Cadeira ();
	Cadeira cadeira2 = new Cadeira ();
	Cadeira cadeira3 = new Cadeira ();
	
	cadeira1.setMarca("Flexform");
	cadeira1.setCor("Preta");
	cadeira1.setQualidade("5 ⭐⭐⭐⭐⭐");
	
	cadeira2.setMarca("Dazz");
	cadeira2.setCor("Vermelha");
	cadeira2.setQualidade("5 ⭐⭐⭐⭐⭐");
	
	cadeira3.setMarca("ThunderX3");
	cadeira3.setCor("Branca");
	cadeira3.setQualidade("5 ⭐⭐⭐⭐⭐");
	
	 System.out.println("-- CADEIRA 1 --");
	 cadeira1.exibir();
	 System.out.println("\n");
	 cadeira1.levantar();
	 cadeira1.abaixar();
	 cadeira1.girar();
	 cadeira1.inclinar();
	 System.out.println("\n");
	 
	 System.out.println("-- CADEIRA 2 --");
	 cadeira2.exibir();
	 System.out.println("\n");
	 cadeira2.levantar();
	 cadeira2.abaixar();
	 cadeira2.girar();
	 cadeira2.inclinar();
	 System.out.println("\n");
	 
	 System.out.println("-- CADEIRA 3 --");
	 cadeira3.exibir();
	 System.out.println("\n");
	 cadeira3.levantar();
	 cadeira3.abaixar();
	 cadeira3.girar();
	 cadeira3.inclinar();
	
	}
}
