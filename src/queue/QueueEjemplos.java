package queue;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import models.Person;

public class QueueEjemplos {
    public QueueEjemplos(){
        runEjemplo1();    
        runEjemplo2();
        runEjemplo3();    
        runEjemplo4();
    }

    private void runEjemplo4() {
        Queue<Person> colaFifo = new ArrayDeque<>();
        //Los PriorityQueue tanbien funcionan como comparadores.
        Queue<Person> colaPrority = new PriorityQueue<>(
            Comparator.comparingInt(Person::edad)
            .thenComparing(Person::nombre).reversed());

        Person[] personas = {
            new Person(1, "Carlos", 25),
            new Person(2, "Ana", 18),
            new Person(3, "David", 21),
            new Person(4, "Juan", 25),
        };
        for (Person person : personas) {
            colaFifo.offer(person);
            colaPrority.offer(person);
        }
        System.out.println("FIFO");
        while (!colaFifo.isEmpty()) {
            System.out.println(colaFifo.poll() +  "-");
        }
        System.out.println();
        while (!colaPrority.isEmpty()) {
            System.out.println(colaPrority.poll() +  "-");
            //Nos ordeno de orden asendenete.
        }
        System.out.println();


    }

    private void runEjemplo3() {
        Queue<Integer> colaFifo = new ArrayDeque<>();
        Queue<Integer> colaPrority = new PriorityQueue<>();

        for (int n : new int [] {8, 2, 5}) {
            colaFifo.offer(n);
            colaPrority.offer(n);
        }
        //Sacar todos los items de las colas hasta que sean vacias
        while (!colaFifo.isEmpty()) {
            System.out.print(colaFifo.poll() +  "-");
        }
        System.out.println();
        while (!colaPrority.isEmpty()) {
            System.out.print(colaPrority.poll() +  "-");
            //Nos ordeno de orden asendenete.
        }
        System.out.println();


    }

    private void runEjemplo2() {
        //** Interfaca padre Deque  -> Queue(poll, offer), Stack(pop, push) la Deque puede terner mas metodos pero esos metodos no son practicos en una cola */

        Deque<Integer> colaArrayDque = new ArrayDeque<>();
        colaArrayDque.offerLast(8);
    }

    //Creacion de colas
    private void runEjemplo1(){
        // Cola tipo linkedList -> FIFO
        Queue<Integer> colaLinkedList = new LinkedList<>();

        //Cola tipo array -> FIFO
        Queue<Integer> colasArrayDeque = new ArrayDeque<>();

        colaLinkedList.offer(10);
        colaLinkedList.offer(20);
        colaLinkedList.offer(30);

        colasArrayDeque.offer(10);
        colasArrayDeque.offer(20);
        colasArrayDeque.offer(30);

        int elemento = colaLinkedList.poll();  //pop()
        colasArrayDeque.poll();

        colaLinkedList.peek();   
        colasArrayDeque.peek();


        System.out.println(colaLinkedList.peek());
        System.out.println(colasArrayDeque.peek());
        System.out.println();

    }


}
