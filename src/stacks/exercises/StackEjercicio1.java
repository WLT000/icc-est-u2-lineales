package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio1 {
    private Deque<Integer> pila = new ArrayDeque<>();
    
    public void insertar(int valor){
        pila.push(valor);
    }
    public String consultar(){
        if(pila.isEmpty()){
            return "Pila vacia";
        }
        return String.valueOf(pila.peek());
    }
    public String retirar(){
        if(pila.isEmpty()){
            return "Pila vacia";
        }
        return String.valueOf(pila.pop());
    }
    public int tamanio(){
        return pila.size();
    }
    public void run(){
        System.out.println("Ejercicio 3.01");
        insertar(4);
        insertar(7);
        System.out.println(consultar());
        System.out.println(retirar());
        System.out.println(tamanio());

        System.out.println("pila vacia");
        pila.clear();
        System.out.println(retirar());
        System.out.println(consultar());

        System.out.println("Caso adicional");
        insertar(8);
        insertar(5);
        insertar(7);
        insertar(1);
        System.out.println(consultar());
        System.out.println(retirar());
        System.out.println(tamanio());

    }

}

