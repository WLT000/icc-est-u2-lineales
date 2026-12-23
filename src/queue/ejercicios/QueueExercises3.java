package queue.ejercicios;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class QueueExercises3 {

    public QueueExercises3() {
        ArrayList<Integer[]> listas = new ArrayList<>();
        listas.add(new Integer[]{10,20,30,40});
        listas.add(new Integer[]{1,2,3});
        listas.add(new Integer[]{});

        Queue<Integer> queue1 = new ArrayDeque<>(List.of(listas.get(0)));
        System.out.println("Original "+ queue1);
        rotar(queue1,2);
        System.out.println("Rotar" + queue1);
        
        Queue<Integer> queue2 = new ArrayDeque<>(List.of(listas.get(1)));
        System.out.println("Original "+ queue2);
        rotar(queue2,4);
        System.out.println("Rotar" + queue2);

        Queue<Integer> queue3 = new ArrayDeque<>(List.of(listas.get(2)));
        System.out.println("Original "+ queue3);
        rotar(queue3,5);
        System.out.println("Rotar" + queue3);
    }

    private void rotar(Queue<Integer> queue1, int i) {
        if(i<0)
            return ;
        if(queue1.isEmpty())
            return ;
        for (int j= 0; j < i;j++) {
            queue1.offer(queue1.poll());

        }

    }
    

}
