package Pessoa;

public class pessoaFisica implements Pessoa {
    @Override
    public void nome(String nome) {
        System.out.println("O nome do pessoa física é  " + nome);
    }


    private Long cpf;



}
