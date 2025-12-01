import java.util.Scanner;

public class scanner {
    public static void main(String a[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number for which you print count:");
        System.out.println("Enter your name:");
        int n=Integer.parseInt(sc.nextLine());
        String name=sc.nextLine();
      
        for(int i=1;i<=n;i++)
        {
            System.out.println(i);
        }
        System.out.println("Your name is:"+name);
    }
    
}
