package Thread_prevention;

 class Washing extends Thread {
     public Washing(String st )
     {
         super(st);
     }

    public void run()
    {
        for(int i=0;i<3;i++)
        {
            System.out.println(currentThread().getName()+ "Yield is called when..");
        }
    }

}
public class yield1
{
    public static void main(String args[])
    {
        Washing w1=new Washing("W1");
        Washing w2=new Washing("W2");
        w1.start();
        Thread.yield();
        w2.start();


    }

}

