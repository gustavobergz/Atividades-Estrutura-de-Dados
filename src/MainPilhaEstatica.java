public class MainPilhaEstatica {
    public static void main(String[] args) {
        PilhaEstatica pilha = new PilhaEstatica(5);

        pilha.empilhar("Prato");
        pilha.empilhar("Copo");
        pilha.empilhar("Talher");
        pilha.empilhar("Xicara");

        System.out.println("Pilha inicial:");
        pilha.exibirElementos();

        System.out.println("\nTopo atual: " + pilha.topo());
        System.out.println("Quantidade de elementos: " + pilha.contar());
        System.out.println("Elemento no índice 1 a partir do topo: " + pilha.obter(1));
        System.out.println("Posição de 'Copo' a partir do topo: " + pilha.buscarElemento("Copo"));

        System.out.println("\nDesempilhado: " + pilha.desempilhar());
        pilha.exibirElementos();

        System.out.println("\nEmpilhando vários elementos: " + pilha.empilharVarios(new String[]{"Travessa", "Panela"}));
        pilha.exibirElementos();

        System.out.println("\nOcorrências de 'Prato': " + pilha.contarOcorrencias("Prato"));
        System.out.println("Substituições feitas: " + pilha.substituir("Prato", "Prato Fundo"));
        pilha.exibirElementos();

        System.out.println("\nRemoções de 'Copo': " + pilha.removerTodas("Copo"));
        pilha.exibirElementos();

        pilha.limpar();
        System.out.println("\nPilha após limpar:");
        pilha.exibirElementos();
    }
}
