package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio5 {
    public String binario(int numero){
        if(numero < 0){
            throw new IllegalArgumentException("El numero no puede ser negativo");
        }
        if(numero == 0){
            return "0";
        }
        Deque<Integer> pila = new ArrayDeque<>();
        while (numero >0) {
            pila.push(numero % 2);
            numero = numero /2;
        }
        StringBuilder resultado = new StringBuilder();
        while (!pila.isEmpty()) {
            resultado.append(pila.pop());
        }
        return resultado.toString();
    }
    public void run(){
        System.out.println("Ejercicio 3.05");
        System.out.println(binario(13));
        System.out.println(binario(8));
        System.out.println(binario(0));
        System.out.println(binario(133));
        
    }
}
