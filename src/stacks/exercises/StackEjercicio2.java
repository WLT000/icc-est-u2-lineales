package stacks.exercises;
import java.util.ArrayDeque;
import java.util.Deque;

public class StackEjercicio2 {
    public String reversa(String text){
        Deque<Character> pila = new ArrayDeque<>();
        for (char letra : text.toCharArray()) {
            pila.push(letra);
        }
        StringBuilder invertido = new StringBuilder();
        while (!pila.isEmpty()) {
            invertido.append(pila.pop());    
        }
        String resultado = invertido.toString();
        return resultado;
    }

    public void run(){
        System.out.println("Ejercicio 3.02");
        System.out.println(reversa("Java"));
        System.out.println(reversa("a b"));
        System.out.println(reversa(""));
        System.out.println(reversa("Jujutsu"));
    }
}
