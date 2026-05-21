package exercicio;

public class Principal {
	
	public static void main(String[] args) {

		Regular r = new Regular();
		Gerente g = new Gerente();
		Estagiario e = new Estagiario();
		
		System.out.println(r.calcularSalario());
		
		System.out.println(g.calcularSalario());
		
		System.out.println(e.calcularSalario());
		
		
	}

}
