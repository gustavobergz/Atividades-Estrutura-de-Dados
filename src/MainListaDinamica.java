public class MainListaDinamica {
    public static void main(String[] args) {

        ListaDinamica lista = new ListaDinamica();

        lista.adicionarElemento("Arroz");
        lista.adicionarElemento("Feijão");
        lista.adicionarElemento("Batata");
        lista.adicionarElemento("Macarrão");
        lista.adicionarElemento("Feijão");

        System.out.println("\nLista inicial:");
        lista.exibirElementos();

        System.out.println("\nQuantidade de elementos: " + lista.contar());

        lista.buscarElemento("Batata");

        System.out.println("\nElemento no índice 2: " + lista.obter(2));

        lista.inserir(2, "Carne");
        System.out.println("\nApós inserir 'Carne' no índice 2:");
        lista.exibirElementos();

        System.out.println("\nRemovido do índice 3: " + lista.removerPorIndice(3));
        lista.exibirElementos();

        System.out.println("\nOcorrências de Feijão: " + lista.contarOcorrencias("Feijão"));

        System.out.println("\nÚltimo índice de Feijão: " + lista.ultimoIndiceDe("Feijão"));

        System.out.println("\nSubstituições feitas: " + lista.substituir("Feijão", "Lentilha"));
        lista.exibirElementos();

        System.out.println("\nRemovendo todas as ocorrências de Arroz...");
        lista.removerTodas("Arroz");
        lista.exibirElementos();

        lista.limpar();
        System.out.println("\nLista após limpar:");
        lista.exibirElementos();
    }
}
