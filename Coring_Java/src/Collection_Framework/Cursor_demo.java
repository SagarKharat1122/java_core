package Collection_Framework;

import javax.lang.model.element.Element;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Vector;

public class Cursor_demo {
    public static void main(String args[])
    {
        Vector<Integer> v=new Vector<>();
        v.add(10);
        v.add(20);

        Enumeration<Integer> e=v.elements();
        while(e.hasMoreElements())
        {
            System.out.println(e.nextElement());
        }
    }

}
