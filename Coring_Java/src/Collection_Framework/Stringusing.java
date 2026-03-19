package Collection_Framework;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class Stringusing {
    public static void main(String args[])
    {
        ArrayList<String> arraylist=new ArrayList<>();
        arraylist.add("S");
        arraylist.add("O");
        arraylist.add("P");
        for(String s:arraylist)
        {
            System.out.print(s);
        }
        System.out.println();
        System.out.println(arraylist);
        System.out.println(arraylist.get(2));


    }

}
