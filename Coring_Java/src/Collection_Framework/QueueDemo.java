package Collection_Framework;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo {
    public void executeQueue()
    {
        Queue<Integer> queue=new LinkedList<>(Arrays.asList(10,20,30,40,0,5,0));
        System.out.println("Queue Elements:"+queue);
        //queue.remove();
        System.out.println(queue);
        //System.out.println(queue.element());
        System.out.println(queue.peek());
        System.out.println(queue.poll());

        System.out.println(queue);


    }
    public void priorityQueue()
    {
        Queue<Integer> queue1=new PriorityQueue<>(Arrays.asList(10,20,30,40));
        System.out.println(queue1);
        queue1.offer(30);
        System.out.println(queue1);

    }
    public static void main(String args[])
    {
        QueueDemo q1=new QueueDemo();
        q1.priorityQueue();

    }

}
