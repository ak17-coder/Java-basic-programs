// Circular Queue using Array
// Approach
// 1.One array location is always empty -- sacrifice
// Because : To avoid ambiguity of empty or full
// 2.Front points to the empty location before the first element(front == 0)
// 3.Rear points to the last inserted element
// Empty condition : front == rear
// Full condn : (rear + 1) % size == front
// Bcoz one loc is always empty, an array of size N can store only N - 1 elements
// Time com : Enqueue -- O(1) , Dequeue -- O(1)
// Space com : O(n)


class CircularQueue
{
    int size;
    int front;
    int rear;
    int queue[];

    // constructor - creates a circular q
    // initially : front = 0, rear = 0
    // queue empty : f == r == 0

    CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

        // Check if the q is full
        // Q becomes full when next pos of rear becomes front
        public boolean isFull()
        {
            return (rear + 1) % size == front;
        }

        // check if empty
        // Q is empty when f == r;
        public boolean isEmpty()
        {
            return front == rear;
        }

        // insert element -- enque
        // steps:
        // 1. Check if q is full
        // 2. Move rear one step
        // 3. Insert element
        public void enque(int value)
        {
            if(isFull())
            {
                System.out.println("Queue is full");
                return;
            }

            rear = (rear + 1) % size;

            queue[rear] = value;
        }

        // Remove element - deque
        // 1. Check if empty
        // 2. move front one step
        // 3. return removed element
        public int deque()
        {
            if(isEmpty())
            {
                System.out.println("Queue is empty");
                return -1;
            }

            front = (front + 1) % size;
            return queue[front];

        }

        // return front element - peek()
        public int peek()
        {
            if(isEmpty())
            {
                System.out.println("Queue is empty");
                return -1;
            }

            return queue[(front + 1) % size];
        }

        // display()
        public void display()
        {
            if(isEmpty())
            {
                System.out.println("Queue is empty");
                return;
            }

            int i = (front + 1) % size;

            do
            {
                System.out.println(queue[i] + " ");
                i = (i + 1) % size;
            }while(i != (rear + 1) % size);

            System.out.println();
        }
    }
