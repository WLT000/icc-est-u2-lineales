package stacks.exercises;

import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicios1 {
    private  String pilaV = "Pila vacía";

    private Deque<Integer> pila = new ArrayDeque<>();

    public void insertar(int valor) {
        pila.push(valor);
    }

    public String consultar() {
        if (pila.isEmpty()) {
            return pilaV;
        }
        return String.valueOf(pila.peek());
    }

    public String retirar() {
        if (pila.isEmpty()) {
            return pilaV;
        }
        return String.valueOf(pila.pop());
    }

    public int tamanio() {
        return pila.size();
    }





}
