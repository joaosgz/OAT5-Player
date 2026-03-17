public class Player {
    private Musica atual;

    public Player(Playlist playlist) {
        this.atual = playlist.getInicio();
    }

    public void play() {
        if (atual == null) {
            System.out.println("Nenhuma música disponível.");
            return;
        }
        System.out.println("Tocando agora: " + atual);
    }

    public void avancar() {
        if (atual == null) {
            System.out.println("Nenhuma música disponível.");
            return;
        }
        if (atual.proximo == null) {
            System.out.println("Já está na última música.");
            return;
        }
        atual = atual.proximo;
        System.out.println("Avançou para: " + atual);
    }

    public void voltar() {
        if (atual == null) {
            System.out.println("Nenhuma música disponível.");
            return;
        }
        if (atual.anterior == null) {
            System.out.println("Já está na primeira música.");
            return;
        }
        atual = atual.anterior;
        System.out.println("Voltou para: " + atual);
    }

    public Musica getAtual() {
        return atual;
    }
}
