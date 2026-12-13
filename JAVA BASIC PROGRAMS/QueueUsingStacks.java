import java.util.ArrayDeque;
import java.util.Deque;
public class QueueUsingStacks
{

        Deque<Integer> addStack = new ArrayDeque<>();
        Deque<Integer> removeStack = new ArrayDeque<>();

        public void enque(int value)
        {
            addStack.push(value);
            System.out.println("Inserted " + value);
        }

        public int deque()
        {
            if(addStack.isEmpty() && removeStack.isEmpty())
                return -1;
            while(!addStack.isEmpty())
            {
                removeStack.push(addStack.pop());
            }
            int value = removeStack.pop();
            return value;
        }

        public int peek()
        {
            if(addStack.isEmpty())
                return -1;
            return addStack.peek();
        }
}

