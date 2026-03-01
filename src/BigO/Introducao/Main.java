package BigO.Introducao;

import java.util.ArrayList;

public class Main {
    static void main() {

        ArrayList<Ninjas> ninjas = new ArrayList<>();
        ninjas.add(new Ninjas("Naruto Uzumaki",17));
        ninjas.add(new Ninjas("Sasuke Uchiha",17));
        ninjas.add(new Ninjas("Sakura Haruno",17));

        // Algoritmo - Constante - O(1) - Complexidade Constante (não depende do tamanho da lista)
        System.out.println(ninjas.get(2));

        //Algoritmo - O(n) - Complexidade Linear
       /* for (Ninjas ninja : ninjas){
            System.out.println(ninja);
        }*/
        System.out.println("==============================");

        // O(n^2)
        for (int i = 0; i < ninjas.size(); i++) {
            for (int j = 0; j < ninjas.size(); j++) {
                System.out.println(ninjas.get(i) + " vs " + ninjas.get(j));
            }
        }
    }






    }

