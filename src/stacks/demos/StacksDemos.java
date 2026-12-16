package stacks.demos;

public class StacksDemos {
    
    public StacksDemos(){

        System.out.println("Demo 1");
        StackDemo1 delimitacion =new StackDemo1();
        boolean bal = delimitacion.run();
        System.out.println(bal);
        
        System.out.println("Demo 2");
        StackDemo2 inversion = new StackDemo2();
        inversion.run(null);

        System.out.println("Demo 3");
        StackDemo3 evaluacion = new StackDemo3();
        evaluacion.run(null);
    }

}
