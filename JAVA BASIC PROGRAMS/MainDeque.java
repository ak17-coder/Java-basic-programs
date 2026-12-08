public class MainDeque
{
    public static void main(String[] args)
    {
        DEQueueArray q = new DEQueueArray(6);

        System.out.println("Insert from front");
        q.insertFromFront(10);
        q.insertFromFront(20);
        q.insertFromFront(30);

        q.display();

        System.out.println("Insert from rear");
        q.insertFromRear(40);
        q.insertFromRear(50);
        q.insertFromRear(60);

        q.display();

        System.out.println("Delete from front");
        System.out.println("Deleted" + q.deleteFromFront());
        System.out.println("Deleted" + q.deleteFromFront());
        System.out.println("Deleted" + q.deleteFromFront());

        q.display();

        System.out.println("Delete from rear");
        System.out.println("Deleted " + q.deleteFromRear());
        System.out.println("Deleted " + q.deleteFromRear());
        System.out.println("Deleted " + q.deleteFromRear());
        System.out.println("Deleted " + q.deleteFromRear());

        q.display();


    }
}
