package Thread_prevention;

public class counter {
    int count=0;
    public void increment()
    {count++;}
}
 class Test
   {
    public static void main(String args[]) throws Exception
    {
        counter c1=new counter();
        Thread t1=new Thread(()->{
        for(int i=0;i<100;i++)
        {
            c1.increment();
        }}
        );

        Thread t2=new Thread(()->{
        for(int i=0;i<100;i++)
        {
            c1.increment();
        }});

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c1.count);

    }
} 



