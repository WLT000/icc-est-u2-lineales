package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class StackEjercicio3 {
    
    public int[] extraer(Deque<Integer> pila, int k){
        if(k < 0){
            throw new IllegalArgumentException("El tamaño no puede ser negativo");
        }
        int cantidad = k;
        if(k >pila.size()){
            cantidad = pila.size();
        }
        int[] elementos = new int[cantidad];
        for(int i = 0; i < cantidad; i++){
            elementos[i] = pila.pop();
        }
        return elementos;
    }
    public void run(){
        System.out.println("Ejercicio 3.03");
        System.out.println("Caso 1, k = 2");
        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(1);
        pila1.push(2);
        pila1.push(3);
        int[] result1 = extraer(pila1, 2);
        System.out.println(Arrays.toString(result1));
        System.out.println(pila1);

        System.out.println("Caso 2, k = 5");
        Deque<Integer> pila2 = new ArrayDeque<>();
        pila2.push(1);
        int[] result2 = extraer(pila2, 5);
        System.out.println(Arrays.toString(result2));
        System.out.println(pila2);

        System.out.println("Caso 3, k = 0");
        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(1);
        int[] result3 = extraer(pila3, 0);
        System.out.println(Arrays.toString(result3));
        System.out.println(pila3);

        System.out.println("Caso adicional, k = 7");
        Deque<Integer> pila4 = new ArrayDeque<>();
        pila4.push(1);
        pila4.push(9);
        pila4.push(5);
        pila4.push(4);
        int[] result4 = extraer(pila4, 7);
        System.out.println(Arrays.toString(result4));
        System.out.println(pila4);

    }
}
