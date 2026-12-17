package stacks;

import java.util.Stack;

import models.Person;

public class StacksEjemplos {

    public StacksEjemplos() {
        //runEjemolo1();
        //runEjemolo2();
        //runEjemolo3();
        //reunEjemplo4();


        //¿Por que la pila de numeros pesa mas que los objetos?
        //los numeros son de tipo primitivo y se guarda el numero, en objetos se guardan referencias de memoras.
    }
    private void reunEjemplo4() {
        System.out.println("\nE4 -> Validador ");
        /** 
         * (a+b) - > TRUE
         * (a+b} - > FALSE
         * [a+b) - > FALSE
         * {(a)+(a+n)} - > TRUE
         */
        String expresion = "{()+()}";
        
        Stack<Character> pila = new Stack<>();
        for (char ch : expresion.toCharArray()) {
            if(ch == '(' || ch == '[' || ch == '{' ){

                pila.push(ch);
            }
            char ultimo = pila.peek();

            if(ultimo == '(' && ch == ')'|| ultimo == '[' && ch == ']' || ultimo == '{' && ch == '}') {
                pila.pop();
            }
        }
        if (pila.isEmpty()){
            System.out.println("Es correcto");
        }else{
            System.out.println("Es incorrecto");
        }
        
    }
    private void runEjemolo3() {
        System.out.println("\nE3 -> Stack de Objetos");

        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1, "Juan", 20));
        stack.push(new Person(2, "Maria", 22));
        stack.push(new Person(3, "Ana", 24));
        stack.push(new Person(4, "Pedro", 25));
        stack.push(new Person(5, "Juan", 30));

        System.out.println("Pila\t"+stack);
        Person p = stack.pop();
        stack.pop();
        //Imprime Ana
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        //imprime a Juan por que se guardo en [Person p = stack.pop()], y al hacer push(p) ah juan los volvemos a integrar a la lista
        System.out.println("Tamanio\t"+stack.size());


    }
    private void runEjemolo2() {
        System.out.println("\nE2  -> Stack");
        //Una pila generico, nos permite tener un arreglo de objetos
        //el tipo debe ser un objeto
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        /**
         * O(n)
         * utilizar getter para bajar complejidad de un metodo creo una variable y retorno la variable O(1)
         * */ 
        System.out.println("Tamanio\t "+stack.size());
        System.out.println("Top\t"+stack.peek());
        System.out.println("Tamanio\t "+stack.size());
        System.out.println("Top\t"+stack.pop());
        System.out.println("Tamanio\t "+stack.size());
        System.out.println("Pila\t"+stack);


    }

    private void runEjemolo1() {
        System.out.println("E1  - Srack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        /** 
         * se guarda el valor de 10 en stack[0] y despues se suma uno a stack.
         */
        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //Peek
        System.out.println("Top: "+ stack[size-1]);

        //Pop
        //--size este metodo primero resta -1 a size para obtener la ultima posicion del stack
        int value = stack[--size];

        System.out.println("Saque  -> " + value);
        System.out.println("New Top  -> " + stack[size - 1]);
        System.out.println("Tamanio  -> " + size);
        System.out.println("Tamanio  -> " + stack.length);

    }
}
