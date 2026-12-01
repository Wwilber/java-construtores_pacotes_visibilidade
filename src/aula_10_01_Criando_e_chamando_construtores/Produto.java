package aula_10_01_Criando_e_chamando_construtores;

public class Produto {
    int quantidadeEstoque;
    Produto(){
        this.quantidadeEstoque = 10;
        System.out.println("Construindo um Produto");
    }

}
