public class ThreadMulti implements Runnable{
    @Override
    public void run() {
        System.out.println("From Theread 1 other class which is Interface Runnable");
    }
}
