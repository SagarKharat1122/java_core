package ThreadingDemo;

public class Thread1 extends Thread{
    public void run()
    {
        System.out.println("Thread1_class:");
        for(int i=0;i<100;i++){
            System.out.println("count:"+i+" "+currentThread().getName());
        }
        for(int i=10;i<200;i=i+2)
        {
            System.out.println(i);
        }
    }
//    Thread1_class:
//    Thread1_class:
//            0 Thread-0
//            0 main
//1 Thread-0
//            1 main
//2 Thread-0
//            3 Thread-0
//            2 main
//4 Thread-0
//            3 main
//5 Thread-0
//            6 Thread-0
//            4 main
//7 Thread-0
//            5 main
//6 main
//7 main
//8 Thread-0
//            8 main
//9 main
//9 Thread-0

}
