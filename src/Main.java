import Iphone.Iphone;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
      Iphone meuIPhone = new Iphone();

      //Reprodutor músical
        System.out.println("====REPRODUTOR DE MÚSICA====");

        meuIPhone.tocar();
        meuIPhone.pausar();
        meuIPhone.selecionarMusica("Racionais - Vida Loka pt1 ");

        //Navegador Internet
        System.out.println("====NAVEGADOR DE INTERNET====");

        meuIPhone.exibirPagina("www.linkedin.com/in/maykofiel");
        meuIPhone.atualizarPagina();
        meuIPhone.adicionarNovaAba();

        //Aparelho Telefônico
        System.out.println("====APARELHO TELEFÔNICO====");

        meuIPhone.ligar();
        meuIPhone.atender();
        meuIPhone.iniciarCorreiosVoz();

    }
}