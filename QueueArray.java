class QueueArray
{
    int size;
    int front;
    int rear;
    int queue[];

    QueueArray(int size)
    {
        this.size = size;
        front = -1;
        rear = -1;
        queue = new int[size];
    }

    // isFull()
    boolean isFull()
    {
        return rear == size -1;
    }

    // isEmpty()
    boolean isEmpty()
    {
        return front == rear;
    }

    // enque
    void enque(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }

        rear++;
        queue[rear] = value;
        System.out.println(value + " inserted");
    }

    // deque
    int deque()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front++;
        int value = queue[front];
        return value;
    }

    //first
    int first()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[front + 1];
    }

    int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return queue[rear];
    }

    // display()
    void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
        }

        for(int i = front + 1; i <= rear; i++)
        {
            System.out.print(queue[i] + " ");
        }

        System.out.println();
    }

    // reverse display()
    void display1()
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
}