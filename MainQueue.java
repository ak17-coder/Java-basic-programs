public class MainQueue
{
    public static void main(String[] args)
    {
        QueueArray q = new QueueArray(5);

        System.out.println("---------");
        System.out.println("Initially");
        System.out.println("---------");

        // display()
        q.display();

        //isEmpty()
        System.out.println("Is empty?" + q.isEmpty());

        System.out.println();

        System.out.println("---------");
        System.out.println("Enque operations");
        System.out.println("----------");

        q.enque(10);
        q.enque(20);
        q.enque(30);
        q.enque(40);
        q.enque(50);

        System.out.println();

        q.display();

        System.out.println();

        System.out.println("---------");
        System.out.println("First ops");
        System.out.println("----------");

        System.out.println();

        System.out.println(q.first());

        System.out.println();

        System.out.println("---------");
        System.out.println("Last ops");
        System.out.println("----------");

        System.out.println();

        System.out.println(q.last());

        System.out.println();

        System.out.println("---------");
        System.out.println("Deque operations");
        System.out.println("----------");

        System.out.println(q.deque());
        System.out.println(q.deque());

        System.out.println();

        System.out.println("---------");
        System.out.println("First after deque");
        System.out.println("----------");

        System.out.println(q.first());

        System.out.println();

        System.out.println("---------");
        System.out.println("Last after deque");
        System.out.println("----------");

        System.out.println(q.last());

        System.out.println();

        System.out.println("---------");
        System.out.println("Delete remaining");
        System.out.println("----------");
        System.out.println(q.deque());
        System.out.println(q.deque());
        System.out.println(q.deque());

        System.out.println("\n---------");
        System.out.println("Display");
        System.out.println("----------");

        q.display();

        System.out.println("Is empty? " + q.isEmpty());

        System.out.println("Deque after queue is empty");

        q.display();

        System.out.println("First : " + q.first());

        System.out.println();

        System.out.println("Last : " + q.last());

        System.out.println();

        System.out.println("Is Full? " + q.isFull());


    }
}
