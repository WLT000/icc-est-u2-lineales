package stacks.exercises;

public class StackEjercicio4 {
    public static class Capasidad {
        private int[] datos;
        private int cantidad;
        
        public Capasidad(int capacidad){
            if(capacidad < 0){
                throw new IllegalArgumentException("La capacidad no puede ser negativo");
            }
            datos = new int[capacidad];
            cantidad = 0;
        }
        public int tamanio(){
            return cantidad;
        }
        public boolean estaVacio(){
            if(cantidad <= 0){
                return true;
            }
            return false;
        }
        public void push(int elemento){
            if(cantidad <= datos.length-1){
                datos[cantidad] = elemento;
                cantidad++;
            }else{
                throw new IllegalStateException("La pila esta llena");
            }
        }
        public int pop(){
            if(cantidad == 0){
                throw new IllegalStateException("La pila esta vacia");
            }
            return datos[--cantidad];
        }
        public int peek() {
            if (cantidad > 0) {
                return datos[cantidad - 1];
            } else {
                throw new IllegalStateException("Pila vacía");
            }
        }
        public int size(){
            return cantidad;
        }
        public boolean isEmpty(){
            return cantidad == 0;
        }
        public boolean isFull() {
            return cantidad == datos.length;
        }

    }
    public void run(){
        System.out.println("Ejercicio 3.04");

        Capasidad pila1 = new Capasidad(2);
        System.out.println("--------------");
        pila1.push(4);
        pila1.push(5);
        if(pila1.isFull()){
            System.out.println("Rechazar");
        }else{
            pila1.push(6);
        }
        System.out.println(pila1);

        System.out.println("--------------");
        Capasidad pila2 = new Capasidad(1);
        pila2.push(8);
        System.out.println("Retorno "+ pila2.pop());
        pila2.push(9);
        System.out.println(pila2);

        System.out.println("-------------");
        Capasidad pila3 = new Capasidad(2);
        if(pila3.isEmpty()){
            System.out.println("Rechazar pop");
        }else{
            pila3.pop();
        }
        System.out.println(pila3 + "size: " + pila3.size());

    }

}
