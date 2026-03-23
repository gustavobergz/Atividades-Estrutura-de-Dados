public class PilhaEncadeada implements OperacoesPilha {
    private No topo;
    private int quantidade;

    public PilhaEncadeada() {
        this.topo = null;
        this.quantidade = 0;
    }

    public void exibirElementos() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return;
        }

        No aux = topo;
        int indice = 0;

        while (aux != null) {
            System.out.println("Pilha[" + indice + "] = " + aux.getConteudo());
            aux = aux.getProx();
            indice++;
        }
    }

    @Override
    public boolean empilhar(String elemento) {
        if (!elementoValido(elemento)) {
            System.out.println("Elemento inválido.");
            return false;
        }

        No novo = new No(elemento);
        novo.setProx(topo);
        topo = novo;
        quantidade++;
        return true;
    }

    @Override
    public String desempilhar() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        String removido = topo.getConteudo();
        topo = topo.getProx();
        quantidade--;
        return removido;
    }

    @Override
    public String topo() {
        if (estaVazia()) {
            System.out.println("A pilha está vazia.");
            return null;
        }

        return topo.getConteudo();
    }

    @Override
    public int contar() {
        return quantidade;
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
        if (indice < 0 || indice >= quantidade) {
            return null;
        }

        No aux = topo;
        int posicao = 0;

        while (aux != null) {
            if (posicao == indice) {
                return aux.getConteudo();
            }

            aux = aux.getProx();
            posicao++;
        }

        return null;
    }

    @Override
    public int buscarElemento(String elemento) {
        if (!elementoValido(elemento)) {
            return -1;
        }

        No aux = topo;
        int indice = 0;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                return indice;
            }

            aux = aux.getProx();
            indice++;
        }

        return -1;
    }

    @Override
    public int removerTodas(String elemento) {
        if (!elementoValido(elemento) || estaVazia()) {
            return 0;
        }

        int removidos = 0;
        No novaPilha = null;
        No aux = topo;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                removidos++;
            } else {
                No novo = new No(aux.getConteudo());
                novo.setProx(novaPilha);
                novaPilha = novo;
            }
            aux = aux.getProx();
        }

        topo = reconstruirOrdemOriginal(novaPilha);
        quantidade -= removidos;
        return removidos;
    }

    @Override
    public int contarOcorrencias(String elemento) {
        if (!elementoValido(elemento)) {
            return 0;
        }

        int cont = 0;
        No aux = topo;

        while (aux != null) {
            if (aux.getConteudo().equals(elemento)) {
                cont++;
            }
            aux = aux.getProx();
        }

        return cont;
    }

    @Override
    public int substituir(String antigo, String novo) {
        if (!elementoValido(antigo) || !elementoValido(novo)) {
            return 0;
        }

        int cont = 0;
        No aux = topo;

        while (aux != null) {
            if (aux.getConteudo().equals(antigo)) {
                aux.setConteudo(novo);
                cont++;
            }
            aux = aux.getProx();
        }

        return cont;
    }

    @Override
    public void limpar() {
        topo = null;
        quantidade = 0;
    }

    @Override
    public boolean estaVazia() {
        return topo == null;
    }

    @Override
    public boolean estaCheia() {
        return false;
    }

    private No reconstruirOrdemOriginal(No inicio) {
        No atual = inicio;
        No anterior = null;

        while (atual != null) {
            No proximo = atual.getProx();
            atual.setProx(anterior);
            anterior = atual;
            atual = proximo;
        }

        return anterior;
    }

    private boolean elementoValido(String elemento) {
        return elemento != null && !elemento.trim().isEmpty();
    }
}
