import java.util.*;
public class all_conditional_statements {
    
    void if_else_statement()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to check even or odd:");
        int n=sc.nextInt();
        if(n%2==0)
        {
            System.out.println("Even Number");
        }
        else{
            System.out.println("Odd Number");
        }

    }
    void else_if_ladder()
    {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter marks to check grade");
         int marks=sc.nextInt();
         if(marks>=90)
         {
            System.out.println("Grade A");
         }
         else if(marks>=80)
         {
            System.out.println("Grade B");
         }
         else if(marks>=70)
         {
            System.out.println("Grade C");
         }
         else if(marks>=60)
         {
            System.out.println("Pass Only");
         }
         else if(marks>=50)
         {
            System.out.println("Fail");
         }
    }

    void calculator()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your choice :");
        int choice;
        do{
        
        System.out.println("1.ADD");
        System.out.println("2.SUB");
        System.out.println("3.MUL");
        System.out.println("4.DIV");
        choice=sc.nextInt();
        switch(choice)
        {
            case 1:add();
                   break;
            case 2:sub();
                   break;
            case 3:mul();
                   break;
            case 4:div();
                   break;
            default:System.out.println("Your choice is wrong..");
            
        }

    }
    while(choice!=5);
    }
    void add()
    {
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter first number:");
        int no1=sc.nextInt();
        System.out.println("Enter second number:");
        int no2=sc.nextInt();
        int result=no1+no2;
        System.out.println("Result is: "+result);
    }

    void sub()
    {
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter first number:");
        int no1=sc.nextInt();
        System.out.println("Enter second number:");
        int no2=sc.nextInt();
        int result=no1-no2;
        System.out.println("Result is: "+result);
    }

    void mul()
    {
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter first number:");
        int no1=sc.nextInt();
        System.out.println("Enter second number:");
        int no2=sc.nextInt();
        int result=no1*no2;
        System.out.println("Result is: "+result);
    }
    void div()
    {
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter first number:");
        int no1=sc.nextInt();
        System.out.println("Enter second number:");
        int no2=sc.nextInt();
        int result=no1/no2;
        System.out.println("Result is: "+result);
    }



    public static void main(String arg[])
    {
         
        all_conditional_statements obj=new all_conditional_statements();
        int choice;
        do{
            System.out.println("1.IF_ELSE");
            System.out.println("2.IF_ELSE_LADDER");
            System.out.println("3.CALCULATOR");
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter Your choice:");
            choice=sc.nextInt();
            switch(choice)
            {
                case 1:obj.if_else_statement();
                       break;
                case 2:obj.else_if_ladder();
                       break;
                case 3:obj.calculator();
                       break;

            }
        
        }
        while(choice!=4);



    }
    
}
