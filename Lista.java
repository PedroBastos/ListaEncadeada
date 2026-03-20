public class Lista {
    private No inicio;

    public Lista() {
        this.inicio = null;
    }

    public void inserirNoFim(int valor) {
        No novoNo = new No(valor);
        if (this.inicio == null) {
            this.inicio = novoNo;
        } else {
            No atual = this.inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novoNo);
        }
    }

    public void removerElemento(int chave) {
        if (this.inicio == null) return;

        if (this.inicio.getInformacao() == chave) {
            this.inicio = this.inicio.getProximo();
            return;
        }

        No anterior = this.inicio;
        No atual = this.inicio.getProximo();

        while (atual != null) {
            if (atual.getInformacao() == chave) {
                anterior.setProximo(atual.getProximo());
                return;
            }
            anterior = atual;
            atual = atual.getProximo();
        }
    }

    public void mostrar() {
        No atual = this.inicio;
        while (atual != null) {
            System.out.print(atual.getInformacao() + " -> ");
            atual = atual.getProximo();
        }
        System.out.println("null");
    }
}