public interface OperacoesPilha {

    boolean empilhar(String elemento);

    String desempilhar();

    String topo();

    int contar();

    int empilharVarios(String[] elementos);

    String obter(int indice);

    int buscarElemento(String elemento);

    int removerTodas(String elemento);

    int contarOcorrencias(String elemento);

    int substituir(String antigo, String novo);

    void limpar();

    boolean estaVazia();

    boolean estaCheia();
}
