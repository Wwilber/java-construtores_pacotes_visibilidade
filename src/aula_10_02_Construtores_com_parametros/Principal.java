package aula_10_02_Construtores_com_parametros;

public class Principal {
    public static void main(String[] args) {
        Produto produto1 = new Produto("Picanha", 10);
        Produto produto2 = new Produto("maminha", 2);

        System.out.println("Produto 1: " + produto1.nome);
        System.out.println("Produto 2: " + produto2.nome);
    }
}
