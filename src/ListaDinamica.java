public class ListaDinamica implements ListaOperacoes {
    No inicio;

    public ListaDinamica() {
        this.inicio = new No(null);
        System.out.println("Lista Dinâmica criada com sucesso!");
    }

    public void adicionarElemento(String conteudo) {
        if(!this.existeInicio()) {
            this.inicio.setConteudo(conteudo);
        } else {
            No novoNo = new No(conteudo);
            No aux = this.inicio;
            while(aux.getProx() != null) {
                aux = aux.getProx();
            }
            aux.setProx(novoNo);
        }
    }

    private boolean existeInicio() {
        if(this.inicio.getConteudo() == null) {
            return false;
        } else {
            return true;
        }
    }

    public void exibirElementos() {
        if(existeInicio()) {
            No aux = this.inicio;
            while(aux.getProx() != null) {
                System.out.println(aux.getConteudo());
                aux = aux.getProx();
            }
            System.out.println(aux.getConteudo());
        } else {
            System.out.println("Não existem elementos na Lista Dinâmica.");
        }
    }

    public void removerElemento(String elemento) {
        if(existeInicio()) {
            if(buscarElemento(elemento)) {
                //removendo primeiro
                if(this.inicio.getConteudo().equals(elemento)) {
                    this.inicio = this.inicio.getProx();
                } else if(this.inicio.getProx() != null) {
                    No aux = this.inicio;
                    do {
                        if(aux.getProx().getConteudo().equals(elemento)) {
                            aux.setProx(aux.getProx().getProx());
                            return;
                        }
                        aux = aux.getProx();
                    } while (aux != null);
                } else {
                    this.inicio.setConteudo(null);
                }

                //removendo intermediário
                //método de busca
            }

        } else {
            System.out.println("Não existem elementos na lista.");
        }
    }

    public boolean buscarElemento(String elemento) {
        No aux = this.inicio;

        do {
            if(aux.getConteudo().equals(elemento)) {
                System.out.println("Elemento " + elemento + " encontrado.");
                return true;
            }
            aux = aux.getProx();
        } while(aux != null);
        System.out.println("Elemento " + elemento + " não encontrado!");
        return false;
    }

    @Override
    public int contar() {

        int cont = 0;
        No aux = inicio;

        while(aux != null && aux.getConteudo() != null) {
            cont++;
            aux = aux.getProx();
        }

        return cont;
    }

    @Override
    public int adicionarVarios(String[] elementos) {

        int cont = 0;

        for(String e : elementos) {
            adicionarElemento(e);
            cont++;
        }

        return cont;
    }

    @Override
    public String obter(int indice) {

        if(indice < 0) return null;

        No aux = inicio;
        int i = 0;

        while(aux != null) {

            if(i == indice) {
                return aux.getConteudo();
            }

            aux = aux.getProx();
            i++;
        }

        return null;
    }

    @Override
    public boolean inserir(int indice, String elemento) {

        if(indice < 0) return false;

        if(indice == 0) {
            No novo = new No(elemento);
            novo.setProx(inicio);
            inicio = novo;
            return true;
        }

        No aux = inicio;
        int i = 0;

        while(aux != null) {

            if(i == indice - 1) {
                No novo = new No(elemento);
                novo.setProx(aux.getProx());
                aux.setProx(novo);
                return true;
            }

            aux = aux.getProx();
            i++;
        }

        return false;
    }

    @Override
    public String removerPorIndice(int indice) {

        if(indice < 0 || inicio == null) return null;

        if(indice == 0) {
            String removido = inicio.getConteudo();
            inicio = inicio.getProx();
            return removido;
        }

        No aux = inicio;
        int i = 0;

        while(aux.getProx() != null) {

            if(i == indice - 1) {
                String removido = aux.getProx().getConteudo();
                aux.setProx(aux.getProx().getProx());
                return removido;
            }

            aux = aux.getProx();
            i++;
        }

        return null;
    }

    @Override
    public void limpar() {
        inicio = null;
    }

    @Override
    public int ultimoIndiceDe(String elemento) {

        int indice = -1;
        int i = 0;

        No aux = inicio;

        while(aux != null) {

            if(aux.getConteudo().equals(elemento)) {
                indice = i;
            }

            aux = aux.getProx();
            i++;
        }

        return indice;
    }

    @Override
    public int contarOcorrencias(String elemento) {

        int cont = 0;

        No aux = inicio;

        while(aux != null) {

            if(aux.getConteudo().equals(elemento)) {
                cont++;
            }

            aux = aux.getProx();
        }

        return cont;
    }

    @Override
    public int substituir(String antigo, String novo) {

        int cont = 0;

        No aux = inicio;

        while(aux != null) {

            if(aux.getConteudo().equals(antigo)) {
                aux.setConteudo(novo);
                cont++;
            }

            aux = aux.getProx();
        }

        return cont;
    }

    @Override
    public int removerTodas(String elemento) {

        int cont = 0;

        while(inicio != null && inicio.getConteudo().equals(elemento)) {
            inicio = inicio.getProx();
            cont++;
        }

        No aux = inicio;

        while(aux != null && aux.getProx() != null) {

            if(aux.getProx().getConteudo().equals(elemento)) {
                aux.setProx(aux.getProx().getProx());
                cont++;
            } else {
                aux = aux.getProx();
            }
        }

        return cont;
    }



}