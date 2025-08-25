package Pessoa;

public interface Pessoa {

    public void nome(String nome);

    default void nomeIgual(){
        System.out.println("PF e PJ tem nome");
    }


}
