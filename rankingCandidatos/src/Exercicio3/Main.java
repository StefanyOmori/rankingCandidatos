package Exercicio3;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        String frase;
        Map<Character, Integer> contador = new HashMap<>();

        System.out.print("Frase --> ");
        frase = sc.next();
        for (char c: frase.toLowerCase().toCharArray()){
            if (Character.isLetter(c)){
                //int valor = contador.get(c);
                //System.out.println(valor);
                contador.put(c,contador.getOrDefault(c,0)+1); //sem ordenação, colocando emm uma árvore é possível a ordenação
            }
        }

        //impressão em ordem alfabética
        Set<Character> chave = contador.keySet();
        TreeSet<Character> arvore = new TreeSet<>(chave);  //criando uma árvore rubro-negra
        for (char c : arvore){
            System.out.println(c+" --> "+contador.get(c));
        }

    }
}