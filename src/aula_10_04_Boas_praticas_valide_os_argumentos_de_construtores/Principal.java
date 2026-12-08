package aula_10_04_Boas_praticas_valide_os_argumentos_de_construtores;

public class Principal {
    public static void main(String[] args) {
        Produto produto1 = new Produto("wilber");
        Produto produto2 = new Produto("Maminha", -15);
        Produto produto3 = new Produto();
        System.out.println();
        System.out.println("Produto 1: " + produto1.nome);
        System.out.println("Produto 1: " + produto1.quantidadeEstoque);
        System.out.println();
        System.out.println("Produto 2: " + produto2.nome);
        System.out.println("Produto 2: " + produto2.quantidadeEstoque);
        System.out.println();
        System.out.println("Produto 3: " + produto3.nome);
        System.out.println("Produto 3: " + produto3.quantidadeEstoque);

    }
}
