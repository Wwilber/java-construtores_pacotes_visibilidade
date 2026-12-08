package aula_10_03_Sobrecarga_de_construtores;

public class Produto {
    static final int QUANTIDADE_ESTOQUE_INICIAL = 30;

    String nome;
    int quantidadeEstoque;

    Produto() {
        // this.quantidadeEstoque = 1250;
        // this.nome = "filé";
    }

    Produto(String nome) {
        this.nome = nome;
        this.quantidadeEstoque = QUANTIDADE_ESTOQUE_INICIAL;
    }

    Produto(String nome, int estoqueInicial) {
        this.nome = nome;
        this.quantidadeEstoque = estoqueInicial;
    }


}
