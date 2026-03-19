package Collection_Framework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Set1 {
    public void setInteface()
    {
        Set<Integer> set1=new HashSet<>();
        set1.add(10);
        set1.add(10);
        set1.add(20);
        System.out.println(set1);

    }
    public void treeClass()
    {
        TreeSet<Integer> tree=new TreeSet<>();
        tree.add(10);
        tree.add(20);
        tree.add(30);
        tree.add(40);
        tree.add(5);
        //tree.add(40);
        System.out.println(tree);
        System.out.println("Ceiling:"+tree.ceiling(12));
        System.out.println("Floor:"+tree.floor(11));
        System.out.println("Headset:"+tree.headSet(30));
        System.out.println("Tail_Set:"+tree.tailSet(20));
        System.out.println("Poll First:"+tree.pollFirst());
        System.out.println("Poll Last:"+tree.pollLast());



        System.out.println("Clone:"+tree.clone());


    }
    public void linkedHashClass()
    {
        LinkedHashSet<Integer> linkedHashSet=new LinkedHashSet<>();
        linkedHashSet.add(10);
        linkedHashSet.add(10);
        linkedHashSet.add(30);
        linkedHashSet.add(40);
        linkedHashSet.add(40);
        System.out.println(linkedHashSet);
        System.out.println(linkedHashSet.contains(10));
    }

    public static void main(String args[])
    {
        Set1 s1=new Set1();
        s1.setInteface();
        s1.treeClass();
        s1.linkedHashClass();
    }


}




