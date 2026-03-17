public class Playlist {
    private Musica inicio;
    private Musica fim;
    private int tamanho;

    public Playlist() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void adicionarNoFim(int id, String nome, String artista) {
        Musica nova = new Musica(id, nome, artista);
        if (fim == null) {
            inicio = nova;
            fim = nova;
        } else {
            nova.anterior = fim;
            fim.proximo = nova;
            fim = nova;
        }
        tamanho++;
    }

    public void removerDoInicio() {
        if (inicio == null) {
            System.out.println("A playlist está vazia.");
            return;
        }
        System.out.println("Removendo: " + inicio);
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            inicio = inicio.proximo;
            inicio.anterior = null;
        }
        tamanho--;
    }

    public void listarDoInicio() {
        if (inicio == null) {
            System.out.println("A playlist está vazia.");
            return;
        }
        System.out.println("Playlist (início → fim):");
        Musica atual = inicio;
        int posicao = 1;
        while (atual != null) {
            System.out.println("  " + posicao + ". " + atual);
            atual = atual.proximo;
            posicao++;
        }
    }

    public void listarDoFim() {
        if (fim == null) {
            System.out.println("A playlist está vazia.");
            return;
        }
        System.out.println("Playlist (fim - início):");
        Musica atual = fim;
        int posicao = tamanho;
        while (atual != null) {
            System.out.println("  " + posicao + ". " + atual);
            atual = atual.anterior;
            posicao--;
        }
    }

    public Musica getInicio() {
        return inicio;
    }

    public int getTamanho() {
        return tamanho;
    }
}
