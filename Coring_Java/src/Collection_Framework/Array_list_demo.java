package Collection_Framework;

import java.util.ArrayList;
import java.util.List;

public class Array_list_demo {
    List<Integer> list=new ArrayList<>();
    List<Integer> list2=new ArrayList<>();
     public static void main(String args[])
    {
        Array_list_demo a1=new Array_list_demo();
        Array_list_demo a2=new Array_list_demo();
        a1.list.add(10);
        a1.list.add(20);
        a1.list.add(30);
        a1.list.add(40);
        a1.list.add(50);
        a1.list.add(60);
        a1.list.add(70);
        a1.list.add(80);
        a1.list.add(90);
        a1.list.add(100);
        System.out.println(a1.list);
        a2.list2.addAll(a1.list);
        System.out.println(a2.list2);
        int size=a2.list2.size();
        System.out.println("Size:"+size);




    }
}
