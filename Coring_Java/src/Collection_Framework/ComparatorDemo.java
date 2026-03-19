package Collection_Framework;

import java.util.Comparator;
import java.util.TreeSet;

class Student
{
    int id;
    String name;
    Student(int id,String name)
    {
        this.id=id;
        this.name=name;
    }

}
public class ComparatorDemo implements Comparator<Student> {

    @Override
    public int compare(Student s1, Student s2) {
        System.out.println("Comparing: " + s1 + "  VS  " + s2);


        if (s1.id > s2.id) {
            System.out.println("Return 1 (s1 > s2)");
            return 1;
        } else if (s1.id < s2.id) {
            System.out.println("Return -1 (s1 < s2)");
            return -1;
        } else {
            System.out.println("Return 0 (Equal)");
            return 0;
        }
    }

    public static void main(String[] args) {
        ComparatorDemo comp = new ComparatorDemo();

        TreeSet<Student> set = new TreeSet<>(comp);

        set.add(new Student(102, "Rahul"));
        set.add(new Student(101, "Rohan"));
        set.add(new Student(103, "Amit"));
        set.add(new Student(101, "Duplicate")); // duplicate id

        System.out.println("Final Set: " + set);
    }
}


