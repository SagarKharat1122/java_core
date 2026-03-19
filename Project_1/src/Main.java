import java.util.*;
public class Main{

    public static void main(String args[])
    {
        CarName c1;
        Scanner sc=new Scanner(System.in);
        try {
            System.out.println("Enter Car Number:");
            String car_number = sc.next();

            System.out.println("##### Car Naming System #####");

            System.out.println("Enter Car Name:");

            int car_name = Integer.parseInt(sc.next());
            c1 = new CarName(car_name, car_number);


            //System.out.println(c1.getCarname());
        }catch(InputMismatchException e)
        {
            System.out.println("Error Occured:"+e.getMessage());
        }

    }

}
