package principal;
import java.util.ArrayList;
import java.util.Collections;

import modelos.Filme;

public class Principal {
    public static void main(String[] args) {

        Filme filmeDaMarcia = new Filme();
        filmeDaMarcia.setDuracaoEmMinutos(150);
        filmeDaMarcia.setNome("IndependenceDay");
        filmeDaMarcia.setAnoDeLancamento(1996);
        filmeDaMarcia.avalia(10);
        
        Filme filmeDoPaulo = new Filme();
        filmeDoPaulo.setDuracaoEmMinutos(200);
        filmeDoPaulo.setNome("Dogville");
        filmeDoPaulo.setAnoDeLancamento(2003);
        filmeDoPaulo.avalia(7);


        ArrayList<Filme> filmes = new ArrayList<>();
        filmes.add(filmeDoPaulo);
        filmes.add(filmeDaMarcia);

        System.out.println("Tamanho da lista: " + filmes.size());
        System.out.println("Primeiro Filme: " + filmes.get(0).getNome());
        System.out.println(filmeDaMarcia.toString());

        Collections.sort(filmes);
        System.out.println("Lista de filmes ordenada: " + filmes);
    }
}