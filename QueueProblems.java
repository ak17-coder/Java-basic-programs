public class QueueProblems
{
    public static void main(String[] args)
    {
        QuuesOpsForProblems q = new QuuesOpsForProblems(5);
        QuuesOpsForProblems q1 = new QuuesOpsForProblems(5);

        q.enque(10);
        q.enque(20);
        q.enque(30);
        q.enque(40);
        q.enque(50);

        System.out.println();

        q1.enque(10);
        q1.enque(20);
        q1.enque(30);
        q1.enque(40);
        q1.enque(50);

        q1.display();

        System.out.println("\nDisplay");
        q.display();

        // 1) Reverse Display
        System.out.println("\nReverse Display");
        q.reverseDisplay();

        // System.out.println("\nDeleted");
        // System.out.println(q.deque());
        // System.out.println(q.deque());

        // 2) Count elements
        System.out.println("\nCount of ELements");
        System.out.println(q.count());

        System.out.println("\nDisplaying remaining elements");
        q.display();

        // 3) Search element
        System.out.println("\nSearching key");
        System.out.println(q.search(9));

        // 4) Search position
        System.out.println("\nSearching Position key");
        System.out.println(q.searchPos(30));

        // 5) Count Evens
        System.out.println("\nNumber of even elements");
        System.out.println(q.countEven());

        // 6) Sum of queues
        System.out.println("\nSum of Even queues");
        System.out.println(q.sumOfQueues());

        // 7) Max in queues
        System.out.println("\nMax in queues");
        System.out.println(q.maxInQueue());

        // 8) Delete front elements n times
        // System.out.println("\nDelete front elements n times");
        // q.deleteNTimes(4);
        // q.display();

        // 9) Remove all evens
        // System.out.println("\nRemove all evens");
        // q.removeEvens();

        System.out.println();

        // 10) Merge two queues
        // QuuesOpsForProblems merged = QuuesOpsForProblems.merge(q, q1);
        // merged.display();

        q.display();

        // 11) Compare two queues
        System.out.println("\nCompare two queues");
        boolean cmp = q.compareTwoQueues(q1);
        System.out.println(cmp);

    }
}
