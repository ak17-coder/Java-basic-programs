public class MainQueue
{
    public static void main(String[] args)
    {
        CircularQueue q = new CircularQueue(7);

        q.enque(10);
        q.enque(20);
        q.enque(30);
        q.enque(40);
        q.enque(50);
        q.enque(60);

        q.display();

        System.out.println();

        System.out.println("Deleted : " + q.deque());
        System.out.println("Deleted : " + q.deque());

        System.out.println();

        q.display();

        q.enque(70);
        q.enque(80);

        System.out.println("Is full?" + q.isFull());

        q.enque(80);
        q.enque(80);

        q.display();

        System.out.println("First element : " + q.peek());

        System.out.println("Is empty?" + q.isEmpty());
        System.out.println("Is full?" + q.isFull());

    }
}
