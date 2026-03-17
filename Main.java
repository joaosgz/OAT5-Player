public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.adicionarNoFim(1, "Imagine", "John Lennon");
        playlist.adicionarNoFim(2, "Billie Jean", "Michael Jackson");
        playlist.adicionarNoFim(3, "Halo", "Beyoncé");
        playlist.adicionarNoFim(4, "Numb", "Linkin Park");
        playlist.adicionarNoFim(5, "Viva La Vida", "Coldplay");

        System.out.println("========================================");
        playlist.listarDoInicio();

        System.out.println("========================================");
        playlist.listarDoFim();

        System.out.println("========================================");
        System.out.println("Simulacao do Player:");
        Player player = new Player(playlist);
        player.play();

        player.avancar();
        player.avancar();
        player.voltar();

        System.out.println("========================================");
        System.out.println("Removendo musica do inicio:");
        playlist.removerDoInicio();

        System.out.println("========================================");
        System.out.println("Playlist atualizada:");
        playlist.listarDoInicio();
        System.out.println("========================================");

        System.out.println("\nReflexao:");
        System.out.println("A lista duplamente encadeada e mais adequada para uma playlist");
        System.out.println("pois permite navegar tanto para a proxima quanto para a musica");
        System.out.println("anterior em O(1), gracas ao ponteiro 'anterior'. Em uma lista");
        System.out.println("simplesmente encadeada, voltar uma musica exigiria percorrer");
        System.out.println("toda a lista desde o inicio, resultando em O(n).");
    }
}
