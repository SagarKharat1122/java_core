package ThreadingDemo;

public class Main {
    public static void main(String args[])
    {
        System.out.println("Hie this is main method");
        Thread1 t1=new Thread1();
        t1.run();
        System.out.println("Making things complicated");

    }

}
