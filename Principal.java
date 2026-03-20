public class Principal {
    public static void main(String[] args) {
        Lista minhaLista = new Lista();

        minhaLista.inserirNoFim(10);
        minhaLista.inserirNoFim(20);
        minhaLista.inserirNoFim(30);

        System.out.println("Lista apos insercoes:");
        minhaLista.mostrar();

        minhaLista.removerElemento(20);
        System.out.println("Lista apos remover o 20:");
        minhaLista.mostrar();
    }
}