public class MainPilhaEncadeada {
    public static void main(String[] args) {
        PilhaEncadeada pilha = new PilhaEncadeada();

        pilha.empilhar("Camisa");
        pilha.empilhar("Calca");
        pilha.empilhar("Jaqueta");
        pilha.empilhar("Meia");

        System.out.println("Pilha inicial:");
        pilha.exibirElementos();

        System.out.println("\nTopo atual: " + pilha.topo());
        System.out.println("Quantidade de elementos: " + pilha.contar());
        System.out.println("Elemento no índice 1 a partir do topo: " + pilha.obter(1));
        System.out.println("Posição de 'Calca' a partir do topo: " + pilha.buscarElemento("Calca"));

        System.out.println("\nDesempilhado: " + pilha.desempilhar());
        pilha.exibirElementos();

        System.out.println("\nEmpilhando vários elementos: " + pilha.empilharVarios(new String[]{"Moletom", "Tenis"}));
        pilha.exibirElementos();

        System.out.println("\nOcorrências de 'Camisa': " + pilha.contarOcorrencias("Camisa"));
        System.out.println("Substituições feitas: " + pilha.substituir("Camisa", "Camisa Social"));
        pilha.exibirElementos();

        System.out.println("\nRemoções de 'Calca': " + pilha.removerTodas("Calca"));
        pilha.exibirElementos();

        pilha.limpar();
        System.out.println("\nPilha após limpar:");
        pilha.exibirElementos();
    }
}
