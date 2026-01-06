package Iphone;

import AparelhoTelefonico.AparelhoTelefonico;
import NavegadorInternet.NavegadorInternet;
import ReprodutorMusical.ReprodutorMusical;

public class Iphone implements AparelhoTelefonico , NavegadorInternet,  ReprodutorMusical {

     //Aparelho Telefônico

    @Override
    public void ligar() {
        System.out.println("LIGANDO...");

    }

    @Override
    public void atender() {
        System.out.println("ATENDENDER CHAMADA.");

    }

    @Override
    public void iniciarCorreiosVoz() {
        System.out.println("INICIANDO CORREIOS DE VOZ.");

    }

    //Reprodutor Musical

    @Override
    public void tocar() {
        System.out.println("TOCANDO MÚSICA.");

    }

    @Override
    public void pausar() {
        System.out.println("PAUSANDO MÚSICA");

    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("SELECIONANDO MÚSICA.");

    }

    //Navegador Internet

    @Override
    public void exibirPagina(String url) {
        System.out.println("EXIBINDO PÁGINA.");

    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("ABA ADICIONADA.");

    }

    @Override
    public void atualizarPagina() {
        System.out.println("PÁGINA ATUALIZADA.");

    }

}