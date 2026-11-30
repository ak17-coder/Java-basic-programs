

public class QuuesOpsForProblems
{
    int count;
    int size;
    int front;
    int rear;
    int queue[];

    QuuesOpsForProblems(int size)
    {
        this.size = size;
        count = 0;
        front = -1;
        rear = -1;
        queue = new int[size];
    }



    boolean isEmpty()
    {
        return front == rear;
    }

    boolean isFull()
    {
        return rear == size - 1;
    }

    void enque(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }

        rear++;
        count++;
        queue[rear] = value;
        System.out.println(value + " inserted");
    }

    int deque()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front++;
        count--;
        int value = queue[front];
        return value;
    }

    int count()
    {
        return count;
    }

    void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        for(int i = front + 1; i <= rear; i++)
        {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    void reverseDisplay()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        for(int i = rear; i >= front + 1; i--)
        {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    int search(int key)
    {
        for(int i = front + 1; i <= rear; i++)
        {
            if(queue[i] == key)
            {
                System.out.print(key + " found at index ");
                return i;
            }
        }

        System.out.println(key + " is not found");
        return -1;
    }

    int searchPos(int key)
    {
        for(int i = front + 1; i <= rear; i++)
        {
            if(queue[i] == key)
            {
                System.out.print(key + " found at position ");
                return i + 1;
            }
        }

        System.out.print(key + " is not found");
        return -1;
    }

    int countEven()
    {
        int countEven = 0;
        for(int i = front + 1; i <= rear; i++)
        {
            if(queue[i] % 2 == 0)
            {
                countEven++;
            }
        }
        return countEven;
    }

    int sumOfQueues()
    {
        int sum = 0;
        for(int i = front + 1; i <= rear; i++)
        {
            sum += queue[i];
        }
        return sum;
    }

    int maxInQueue()
    {
        int max = Integer.MIN_VALUE;
        for(int i = front + 1; i <= rear; i++)
        {
            if(queue[i] > max)
            {
                max = queue[i];
            }
        }
        return max;
    }

    void deleteNTimes(int num)
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        int s = 0;
        while(s != num)
        {
            front++;
            count--;
            s++;
        }
        System.out.println("Deleted front elements " + num + " times");
    }

    void removeEvens()
    {
        int arr[] = new int[size];
        int j = 0;
        for(int i = front + 1; i <= rear; i++)
        {
            if(queue[i] % 2 != 0)
            {
                arr[j] = queue[i];
                j++;
            }
        }

        for(int i : arr)
            System.out.print(i + " ");
    }

    // public static QuuesOpsForProblems merge(QuuesOpsForProblems q, QuuesOpsForProblems q1)
    // {
    //     QuuesOpsForProblems q2 = new QuuesOpsForProblems(9);

    //     while(!q.isEmpty() || !q1.isEmpty())
    //     {
    //         while(!q.isEmpty())
    //             q2.enque(q.deque());

    //         while(!q1.isEmpty())
    //             q2.enque(q1.deque());
    //     }

    //     return q2;
    // }

    boolean compareTwoQueues(QuuesOpsForProblems q1)
    {
        if(this.size != q1.size)
            return false;

        for(int i = 0; i < this.size; i++)
        {
            if(this.queue[this.front + 1 + i] != q1.queue[q1.front + 1 + i])
                return false;
        }
        return true;
    }

}
