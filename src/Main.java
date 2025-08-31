public class Main {
    public static void main(String[] args) {
        Iphone meuIphone = new Iphone();

        // Testando Reprodutor Musical
        meuIphone.tocarMusica("Shape of You");
        meuIphone.pausarMusica();
        meuIphone.pararMusica();

        // Testando Aparelho Telefônico
        meuIphone.ligar("123456789");
        meuIphone.atender();
        meuIphone.desligar();

        // Testando Navegador
        meuIphone.abrirPagina("https://www.apple.com");
        meuIphone.atualizarPagina();
        meuIphone.fecharPagina();
    }
}
