public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {

    // Reprodutor Musical
    @Override
    public void tocarMusica(String nomeMusica) {
        System.out.println("Tocando a música: " + nomeMusica);
    }

    @Override
    public void pausarMusica() {
        System.out.println("Música pausada");
    }

    @Override
    public void pararMusica() {
        System.out.println("Música parada");
    }

    // Aparelho Telefônico
    @Override
    public void ligar(String numero) {
        System.out.println("Ligando para: " + numero);
    }

    @Override
    public void atender() {
        System.out.println("Chamada atendida");
    }

    @Override
    public void desligar() {
        System.out.println("Chamada encerrada");
    }

    // Navegador de Internet
    @Override
    public void abrirPagina(String url) {
        System.out.println("Abrindo página: " + url);
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Página atualizada");
    }

    @Override
    public void fecharPagina() {
        System.out.println("Página fechada");
    }
}
