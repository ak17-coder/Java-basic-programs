

public class LinkedListProblems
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
        while(temp != null)
        {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
        System.out.print("null");
    }

    static int getMiddle(Node head)
    {
        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    public static int getFifthEvenNumber(Node head)
    {
        Node temp = head;
        int count = 0;

        while(temp != null)
        {
            if(temp.data % 2 == 0)
            {
                count++;

                if(count == 5)
                {
                    return temp.data;
                }
            }

            temp = temp.next;
        }

        return -1;
    }

    public static int getDecimalValue(Node head)
    {
        int count = 0;

        Node temp = head;

        while(temp != null)
        {
            count++;
            temp = temp.next;
        }

        int[] arr = new int[100];
        int j = 0;
        temp = head;

        while(temp != null)
        {
            arr[j] = temp.data;
            j++;
            temp = temp.next;
        }

        int decimal = 0;

        for(int i = count - 1; i >= 0; i--)
        {
            decimal = decimal * 10 + arr[i];
        }

        return decimal;
    }

    public static boolean isPalindrome(Node head)
    {
        int count = 0;
        Node temp = head;

        while(temp != null)
        {
            count++;
            temp = temp.next;
        }

        int[] arr = new int[count];
        temp = head;

        for(int i = 0; i < count; i++)
        {
            arr[i] = temp.data;
            temp = temp.next;
        }

        int i = 0;
        int j = count - 1;

        while(i < j)
        {
            if(arr[i] != arr[j])
            {
                return false;
            }

            i++;
            j--;
        }

        return true;
    }

    public static boolean isSame(Node head1, Node head2)
    {
        Node temp1 = head1;
        Node temp2 = head2;

        while(temp1 != null && temp2 != null)
        {
            if(temp1.data != temp2.data)
            {
                return false;
            }

            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return temp1 == null && temp2 == null;
    }



    public static void main(String[] args)
    {
        Node head1 = null;

        head1 = insertAtEnd(2, head1);
        head1 = insertAtEnd(5, head1);
        head1 = insertAtEnd(2, head1);
        head1 = insertAtEnd(5, head1);
        head1 = insertAtEnd(2, head1);
        // head = insertAtEnd(25, head);
        printList(head1);

        Node head2 = null;
        head2 = insertAtEnd(2, head2);
        head2 = insertAtEnd(5, head2);
        head2 = insertAtEnd(2, head2);
        head2 = insertAtEnd(5, head2);
        head2 = insertAtEnd(2, head2);
        printList(head2);

        System.out.println();

        int middle = getMiddle(head1);
        System.out.println(middle);

        System.out.println();

        int fifthEven = getFifthEvenNumber(head1);
        System.out.println(fifthEven);

        int reverse = getDecimalValue(head1);
        System.out.println(reverse);

        boolean palindrome = isPalindrome(head1);
        System.out.println(palindrome);

        boolean isSame = isSame(head1, head2);
        System.out.println(isSame);
    }
}
