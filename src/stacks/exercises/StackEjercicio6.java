package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio6 {
    public Deque<Integer> copiaPila(Deque<Integer> original){
        Deque<Integer> copia = new ArrayDeque<>();
        if(original == null){
            return copia;
        }
        Deque<Integer> auxiliar = new ArrayDeque<>();
        while (!original.isEmpty()) {
            auxiliar.push(original.pop());
        }
        while (!auxiliar.isEmpty()) {
            int e = auxiliar.pop();
            original.push(e);
            copia.push(e);
        }
        return copia;
    }
    public String texto(Deque<Integer> pila){
        Deque<Integer> auxiliar = new ArrayDeque<>();
        StringBuilder resultado = new StringBuilder("[");
        while (!pila.isEmpty()) {
            auxiliar.push(pila.pop());
        }
        while (!auxiliar.isEmpty()) {
            int e = auxiliar.pop();
            if (resultado.length() > 1){
                resultado.append(", ");
            }
            resultado.append(e);
            pila.push(e);
        }
        resultado.append("]");
        return resultado.toString();


    }
    public void run(){
        System.out.println("Ejercicio 3.06");
        System.out.println("-------------------");
        Deque<Integer> original1 = new ArrayDeque<>();
        original1.push(1);
        original1.push(2);
        original1.push(3);
        Deque<Integer> copia1 = copiaPila(original1);
        System.out.println("Original" + texto(original1)+ "Copia" +texto(copia1));

        System.out.println("-------------------");
        Deque<Integer> original2 = new ArrayDeque<>();
        Deque<Integer> copia2 = copiaPila(original2);
        System.out.println("Original" + texto(original2)+ "Copia" +texto(copia2));

        System.out.println("-------------------");
        Deque<Integer> original3 = new ArrayDeque<>();
        original3.push(5);
        original3.push(5);
        Deque<Integer> copia3 = copiaPila(original3);
        System.out.println("Original" + texto(original3)+ "Copia" +texto(copia3));

        System.out.println("-------------------");
        Deque<Integer> original4 = new ArrayDeque<>();
        original4.push(9);
        original4.push(1);
        Deque<Integer> copia4 = copiaPila(original4);
        copia4.push(17);
        System.out.println("Original" + texto(original4)+ "Copia" +texto(copia4));

    }
}
