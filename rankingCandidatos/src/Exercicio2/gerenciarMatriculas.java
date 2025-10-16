package Exercicio2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class gerenciarMatriculas {
    public static void main(String[] args) {
        Set<Aluno> turmaBD = new HashSet<>();

        turmaBD.add(new Aluno("A",10,"A"));
        turmaBD.add(new Aluno("B",20,"B"));
        turmaBD.add(new Aluno("C",10,"C"));
        turmaBD.add(new Aluno("D",30,"D"));

        Set<Aluno> turmaED = new HashSet<>();

        turmaED.add(new Aluno("B",20,"B"));
        turmaED.add(new Aluno("D",30,"D"));
        turmaED.add(new Aluno("E",40,"E"));

        //listagem de todos os alunos matriculados
        /*System.out.println("Lista de todos os alunos matriculados");
        Set<Aluno> uniao = new HashSet<>(turmaBD);
        uniao.addAll(turmaED);
        uniao.forEach(aluno -> System.out.println(aluno));*/


        //listagem dos alunos matriculados somente em banco de dados
        /*System.out.println("\nLista dos alunos matriculados em banco de dados");
        Set<Aluno> soBD = new HashSet<>(turmaBD);
        soBD.removeAll(turmaED);
        soBD.forEach(aluno -> System.out.println(aluno));*/


        //listagem dos alunos que estão matriculados nas duas disciplinas
        System.out.println("\nLista dos alunos matriculados nas duas disciplinas");
        Set<Aluno> nasDuas = new HashSet<>(turmaBD);
        nasDuas.retainAll(turmaED);
        //nasDuas.forEach(aluno -> System.out.println(aluno));
        //forEach de baixo é a mesma coisa que a de cima, só que sem critérios
        nasDuas.forEach(System.out::println);

        //no python o map se chama tupla, possui chave e valor



        //listagem dos alunos matriculados somente em estrutura de dados
        /*System.out.println("\nLista dos alunos matriculados em estrutura de dados");
        Set<Aluno> soED = new HashSet<>(turmaED);
        soED.removeAll(turmaBD);
        soED.forEach(aluno -> System.out.println(aluno));*/

        //turmaBD.forEach(aluno -> System.out.println(aluno));

    }
}
