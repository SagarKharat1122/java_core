public class Multithreaded extends Thread{
  public void run()
  {
      ThreadMulti t1=new ThreadMulti();
      System.out.println("Thread call from other class:");
      for(int i=0;i<5;i++)
      {

          try{sleep(1000);}catch(Exception e)
          {
              System.out.println("why this happen"+e.getMessage());
              System.out.println("Kya re bhosadike");
          }

          System.out.println(i);
          t1.run();
//          finally
//          {
//              System.out.println(i);
//          }
      }
  }

}
