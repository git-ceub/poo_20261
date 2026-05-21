package aula2;

public class Principal {
	
	public static void main (String[] args) {
		
		PessoaFisica pf1 = new PessoaFisica();
		pf1.cpf = "888888888";
		pf1.email = "molina@gmail.com";
		pf1.endereco = "Quadra 103 ";
		pf1.telefone = "8798989";
		
		PessoaJuridica pj1 = new PessoaJuridica();
		pj1.cnpj = "0000000000/0001-87";
		pj1.email = "google@gmail.com";
		pj1.endereco = "65465456456";
		
		
	}

}
