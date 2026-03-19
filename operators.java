public class operators {

    void logical_or_operator()
    {
         int a=10;
         int b=20;
         int c=30;
         if(a<b||a>c)
        {
            System.out.println("A is less but not from c ");
        }
    }
    void logical_and_operator()
    {
         int a=10;
         int b=20;
         int c=30;
         if(a<b||b<c)
        {
            System.out.println("Both are correct ");
        }
    }
    void logical_not_operator()
    {
        int a=10;
        int b=30;
        if(!(a<b))
        {
            System.out.println("Inverse a is small");
        }
        else{
            System.out.println("world");
        }
        
    }
    public static void main(String args[])
    {
        System.out.println("****All methods of Operators****");

        operators op=new operators();
        op.logical_and_operator();
        op.logical_or_operator();
        op.logical_not_operator();

    }
    
}
