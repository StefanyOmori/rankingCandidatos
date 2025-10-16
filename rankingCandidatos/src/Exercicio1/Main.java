package Exercicio1;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Candidato> lista = new ArrayList<>();

        lista.add(new Candidato(6.5,10,"A"));
        lista.add(new Candidato(3,2,"B"));
        lista.add(new Candidato(9.7,15,"C"));
        lista.add(new Candidato(9.7,23,"D"));

        //lista.sort(Comparator.comparing(Candidato::getNota));

        //criterio de ordenação
        Comparator<Candidato> criterio = Comparator.comparing(Candidato::getNota).thenComparing(Candidato::getAnos).reversed().thenComparing(Candidato::getNome);

        //aplica o critério de ordenação na lista
        lista.sort(criterio);

        //impressão
        lista.forEach(candidato -> System.out.println(candidato.toString()));

        /*for (Candidato c:lista){
            System.out.println(c.getNota());
        }*/



    }
}
