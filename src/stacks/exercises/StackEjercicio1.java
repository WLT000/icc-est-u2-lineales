package stacks.exercises;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class StackEjercicio1 {
    public static class RegistroResultados{
        private List<String> salida;
        private int tamanio ;

        public RegistroResultados(List<String> salida, int tamanio) {
            this.salida = salida;
            this.tamanio = tamanio;
        }

        public List<String> getSalida() {
            return salida;
        }

        public int getTamanio() {
            return tamanio;
        }
    }
    public RegistroResultados ejecutarOperaciones(List<String> ejecutar){
        Deque<Integer> pila = new ArrayDeque<>();
        List<String> salida = new ArrayList<>();
        for (String ejec : ejecutar) {
            String cmd = ejec.trim();
            if(cmd.startsWith("push")){
                int valor = Integer.parseInt(cmd.substring(5).trim());
                pila.push(valor);
            }else if(cmd.equals("peek")){
                salida.add(pila.isEmpty() ? "pila vacía" : String.valueOf(pila.peek()));
            }else if (cmd.equals("pop")) {
                salida.add(pila.isEmpty() ? "Pila vacía" : String.valueOf(pila.pop()));
            }else if (cmd.equals("size")){
                salida.add(String.valueOf(pila.size()));
            }
        }
        RegistroResultados resultado = new RegistroResultados(salida, pila.size());
        return resultado; 
    }
}
