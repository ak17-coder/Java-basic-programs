public class DEQueueArray
{
    int front;
    int rear;
    int size;
    int[] deque;

    public DEQueueArray(int size)
    {
        this.size = size;
        deque = new int[size];
        front = -1;
        rear = -1;
    }

    void insertFromFront(int value)
    {
        // Step1 : Check Overflow
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("Deque Overflow");
            return;
        }

        // Step2 : Empty Queue
        if(front == -1)
            front = rear = 0;

        // Step3 : Circular movement
        else if(front == 0)
            front = size - 1;

        // Step4 : Move front backward
        else
            front--;

        // Step5 : insert element
        deque[front] = value;
    }

    void insertFromRear(int value)
    {
        // Step1 : Check Overflow
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("Deque Overflow");
            return;
        }

        // Step2 : Empty Queue
        if(front == -1)
            front = rear = 0;

        // Step3 : Circular movement
        else if(rear == size - 1)
            rear = 0;

        // Step4 : Move front forward
        else
            rear++;

        // Step5 : insert element
        deque[rear] = value;
    }

    // Delete from front
    int deleteFromFront()
    {
        // Step1 : Check Underflow
        if(front == -1)
        {
            System.out.println("Deque underflow");
            return -1;
        }

        int value = deque[front];

        //Step2 : Single element
        if(front == rear)
            front = rear - 1;

        // Step3 : Circular movement
        else if(front == size - 1)
            front = 0;

        // Step4 : front forward
        else
            front++;

        return value;
    }

    int deleteFromRear()
    {
        // Step1 : Check Underflow
        if(rear == -1)
        {
            System.out.println("Deque underflow");
            return -1;
        }

        int value = deque[rear];

        //Step2 : Single element
        if(front == rear)
            front = rear = -1;

        // Step3 : Circular movement
        else if(rear == 0)
            rear = size - 1;

        // Step4 : rear backward
        else
            rear--;

        return value;
    }

    void display()
    {
        if(front == -1)
        {
            System.out.println("DEqueue is empty");
            return;
        }

        int i = front;

        while(true)
        {
            System.out.println(deque[i] + " ");

            if(i == rear)
                break;

            i = (i + 1) % size;
        }
    }
}
