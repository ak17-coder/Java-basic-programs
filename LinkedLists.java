public class LinkedLists
{
    public static Node insertAtEnd(int value, Node head)
    {
        Node lastNode = new Node();
        lastNode.data = value;
        lastNode.next = null;

        Node currentLastNode = head;

        if(head == null)
        {
            return lastNode;
        }

        else
        {
            while(currentLastNode.next != null)
            {
                currentLastNode = currentLastNode.next;
            }
        }

        currentLastNode.next = lastNode;
        return head;
    }

    public static void printList(Node head)
    {
        Node temp = head;

        System.out.print("head" + " --> ");
        while(temp != head)
        {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
        System.out.print("null");
    }

    public static Node getNNode(Node head, int n)
    {
        if(head == null)
            return null;

        if(n <= 0)
            return null;

        int count = 1;
        while(count <= n)
        {
            count++;
            if(head == null)
                return null;
            head = head.next;
        }

        return head;

    }

    public static int getNoofNodes(Node head)
    {
        if(head == null)
            return 0;

        int count = 0;
        while(head != null)
        {
            count++;
            head = head.next;
        }

        return count;
    }

    public static int sumOfAllNodes(Node head)
    {
        if(head == null)
            return 0;

        int sum = 0;
        while(head != null)
        {
            sum = sum+ + head.data;
            head = head.next;
        }

        return sum;
    }

    public static int getEvenSum(Node head)
    {
        int evenSum = 0;
        int count = 0;

        while(head != null)
        {
            if(count % 2 == 0)
                evenSum = evenSum + head.data;
            count++;
            head = head.next;
        }
        return evenSum;
    }

    public static int getDiffOfEvenAndOdd(Node head)
    {
        int evenSum = 0;
        int oddSum = 0;
        int count = 0;

        while(head != null)
        {
            if(count % 2 == 0)
                evenSum = evenSum + head.data;
            else
                oddSum = oddSum + head.data;
            count++;
            head = head.next;
        }
        int diff = Math.abs(evenSum - oddSum);
        return diff;
    }

    public static void joinTwoLists(Node head1, Node head2)
    {
        if(head1 == null)
            return;

        while(head1.next != null)
            head1 = head1.next;

        head1.next = head2;
    }

    public static void circularLinkedLists(Node head1, Node head2)
    {
        if(head1 == null && head2 == null)
            return;

        if(head1 == null)
        {
            Node Listhead2 = head2;

            while(head2.next != null)
                head2 = head2.next;

            head2.next = Listhead2;
            return;
        }

        if(head2 == null)
        {
            Node Listhead1 = head1;

            while(head1.next != null)
                head1 = head1.next;

            head1.next = Listhead1;
            return;
        }

        Node Listhead1 = head1;

        while(head1.next != null)
            head1 = head1.next;

        head1.next = head2;

        while(head2.next != null)
            head2 = head2.next;

        head2.next = Listhead1;

    }
    public static void main(String[] args)
    {
        // Node head1
        Node head1 = null;

        head1 = insertAtEnd(1, head1);
        head1 = insertAtEnd(2, head1);
        head1 = insertAtEnd(6, head1);
        head1 = insertAtEnd(9, head1);
        printList(head1);

        System.out.println();

        // Get Nth Node
        // head = getNNode(head, 1);
        // printList(head);

        // Get no. of nodes
        int cnt = getNoofNodes(head1);
        System.out.println(cnt);

        // Get sum of all nodes
        int sum = sumOfAllNodes(head1);
        System.out.println(sum);

        // Get sum of even nodes
        int evenSum = getEvenSum(head1);
        System.out.println(evenSum);

        // Difference between even and odd nodes
        int diff = getDiffOfEvenAndOdd(head1);
        System.out.println(diff);

        // head2
        Node head2 = null;
        head2 = insertAtEnd(3, head2);
        head2 = insertAtEnd(4, head2);
        head2 = insertAtEnd(6, head2);
        head2 = insertAtEnd(9, head2);
        printList(head2);

        System.out.println();

        // Join two lists
        // joinTwoLists(head1, head2);
        // printList(head1);

        System.out.println();

        // Circular Linked Lists
        circularLinkedLists(head1, head2);
        printList(head1);
    }
}
