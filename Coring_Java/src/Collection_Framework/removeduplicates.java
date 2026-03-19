package Collection_Framework;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class removeduplicates {
    List<Integer> list=new ArrayList<>(Arrays.asList(10,10,20,30,40,30));
    List<Integer> list1=new ArrayList<>();
    public static void main(String args[])
    {
        removeduplicates r1=new removeduplicates();
        System.out.println("Size of arraylist:"+r1.list.size());
        //System.out.println(r1.list);
        System.out.println(r1.list);

        for(Integer i:r1.list)
        {
            if(!r1.list1.contains(i))
            {
                r1.list1.add(i);
            }
        }
        System.out.println(r1.list1);



    }


}
