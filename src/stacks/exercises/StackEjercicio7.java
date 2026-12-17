package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio7 {
    public int eliminar(Deque<Integer> pila, int x){
        Deque<Integer> auxiliar = new ArrayDeque<>();
        int eliminados = 0;
        while (!pila.isEmpty()) {
            int e= pila.pop();
            if(e == x){
            }else{
                auxiliar.push(e);
            }
        }
        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }
        return eliminados;
    }
    public String texto(Deque<Integer> pila){
        Deque<Integer> auxiliar = new ArrayDeque<>();
        StringBuilder resultado = new StringBuilder("[");
        while (!pila.isEmpty()) {
            auxiliar.push(pila.pop());
        }
        while (!auxiliar.isEmpty()) {
            int e = auxiliar.pop();
            if (resultado.length() > 1) {
                resultado.append(", ");
            }
            resultado.append(e);
            pila.push(e);
        }
        resultado.append("]");
        return resultado.toString();
    }
    public void run(){
        System.out.println("Ejercicio 3.07");
        System.out.println("-----------------");
        Deque<Integer> pila1 = new ArrayDeque<>();
        pila1.push(2);
        pila1.push(4);
        pila1.push(2);
        pila1.push(7);
        int cantidad1 = eliminar(pila1, 2);
        System.out.println("Estado "+ texto(pila1)+ "Cantidad "+ cantidad1);

        System.out.println("-----------------");
        Deque<Integer> pila2 = new ArrayDeque<>();
        pila2.push(1);
        pila2.push(3);
        int cantidad2 = eliminar(pila2, 8);
        System.out.println("Estado "+ texto(pila2)+ "Cantidad "+ cantidad2);

        System.out.println("-----------------");
        Deque<Integer> pila3 = new ArrayDeque<>();
        pila3.push(5);
        pila3.push(5);
        int cantidad3 = eliminar(pila3, 5);
        System.out.println("Estado "+ texto(pila3)+ "Cantidad "+ cantidad3);

        System.out.println("-----------------");
        Deque<Integer> pila4 = new ArrayDeque<>();
        pila4.push(3);
        pila4.push(1);
        pila4.push(3);
        pila4.push(6);
        pila4.push(3);
        int cantidad4 = eliminar(pila4, 3);
        System.out.println("Estado "+ texto(pila4)+ "Cantidad "+ cantidad4);

    }


    
    
}
