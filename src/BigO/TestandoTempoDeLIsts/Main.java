package BigO.TestandoTempoDeLIsts;

import java.util.ArrayList;
import java.util.LinkedList;

public class Main {
    static void main() {

        long inicio;
        long fim;
        long tempo;


        ArrayList<Integer> list = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        //O(n)
        for (int i = 0; i < 22090500; i++) {
            list.add(i);
            linkedList.add(i);
        }

        //Array List - complexidade linear / O(n)
        inicio = System.nanoTime();
        list.remove(250);
        fim = System.nanoTime();
        tempo = fim - inicio;
        System.out.println("Tempo Array List: " + tempo + " ns");

        //Linked List - complexidade constante / O(1)
        inicio = System.nanoTime();
        linkedList.remove(250);
        fim = System.nanoTime();
        tempo = fim - inicio;
        System.out.println("Tempo Linked List: " + tempo + " ns");

        //esses notacoes tipo: "o(n)" são notacões de BigO
    }
}
