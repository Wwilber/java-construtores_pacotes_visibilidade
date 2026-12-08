package aula_10_04_Boas_praticas_valide_os_argumentos_de_construtores;

import java.util.Objects;

public class Produto {
    static final int QUANTIDADE_ESTOQUE_INICIAL = 30;

    String nome;
    int quantidadeEstoque;

    Produto() {
        Objects.requireNonNull(nome, "nome é obrigatório");
       this.quantidadeEstoque = 1250;
       this.nome = "filé";
    }

    Produto(String nome) {
        Objects.requireNonNull(nome, "nome é obrigatório");
        this.nome = nome;
        this.quantidadeEstoque = QUANTIDADE_ESTOQUE_INICIAL;
    }

    Produto(String nome, int estoqueInicial) {
        Objects.requireNonNull(nome, "nome é obrigatório");
        if(estoqueInicial < 0){
            throw new IllegalArgumentException("Estoque inicial não pode ser negativo!!!!");
        }
        this.nome = nome;
        this.quantidadeEstoque = estoqueInicial;
    }


}
