public class PilhaEstatica implements OperacoesPilha {
    private final String[] pilha;
    private int topo;

    public PilhaEstatica(int capacidade) {
        if (capacidade <= 0) {
            throw new IllegalArgumentException("A capacidade da pilha deve ser maior que zero.");
        }

        this.pilha = new String[capacidade];
        this.topo = -1;
    }

    public void exibirElementos() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return;
        }

        for (int i = topo; i >= 0; i--) {
            System.out.println("Pilha[" + i + "] = " + pilha[i]);
        }
    }

    @Override
    public boolean empilhar(String elemento) {
        if (!elementoValido(elemento)) {
            System.out.println("Elemento inválido.");
            return false;
        }

        if (estaCheia()) {
            System.out.println("A pilha está cheia.");
            return false;
        }

        pilha[++topo] = elemento;
        return true;
    }

    @Override
    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        String removido = pilha[topo];
        pilha[topo] = null;
        topo--;
        return removido;
    }

    @Override
    public String topo() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        return pilha[topo];
    }

    @Override
    public int contar() {
        return topo + 1;
    }

    @Override
    public int empilharVarios(String[] elementos) {
        if (elementos == null || elementos.length == 0) {
            return 0;
        }

        int adicionados = 0;

        for (String elemento : elementos) {
            if (empilhar(elemento)) {
                adicionados++;
            }
        }

        return adicionados;
    }

    @Override
    public String obter(int indice) {
        if (indice < 0 || indice > topo) {
            return null;
        }

        return pilha[topo - indice];
    }

    @Override
    public int buscarElemento(String elemento) {
        if (!elementoValido(elemento)) {
            return -1;
        }

        for (int i = topo; i >= 0; i--) {
            if (pilha[i].equals(elemento)) {
                return topo - i;
            }
        }

        return -1;
    }

    @Override
    public int removerTodas(String elemento) {
        if (!elementoValido(elemento) || estaVazia()) {
            return 0;
        }

        int removidos = 0;
        int novoTopo = -1;

        for (int i = 0; i <= topo; i++) {
            if (pilha[i].equals(elemento)) {
                removidos++;
            } else {
                pilha[++novoTopo] = pilha[i];
            }
        }

        for (int i = novoTopo + 1; i <= topo; i++) {
            pilha[i] = null;
        }

        topo = novoTopo;
        return removidos;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        if (!elementoValido(elemento)) {
            return 0;
        }

        int cont = 0;

        for (int i = 0; i <= topo; i++) {
            if (pilha[i].equals(elemento)) {
                cont++;
            }
        }

        return cont;
    }

    @Override
    public int substituir(String antigo, String novo) {
        if (!elementoValido(antigo) || !elementoValido(novo)) {
            return 0;
        }

        int cont = 0;

        for (int i = 0; i <= topo; i++) {
            if (pilha[i].equals(antigo)) {
                pilha[i] = novo;
                cont++;
            }
        }

        return cont;
    }

    @Override
    public void limpar() {
        while (topo >= 0) {
            pilha[topo] = null;
            topo--;
        }
    }

    @Override
    public boolean estaVazia() {
        return topo == -1;
    }

    @Override
    public boolean estaCheia() {
        return topo == pilha.length - 1;
    }

    private boolean elementoValido(String elemento) {
        return elemento != null && !elemento.trim().isEmpty();
    }
}
