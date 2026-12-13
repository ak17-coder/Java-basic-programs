
import java.util.*;

class Deque {

    public static void DemoDeque() {
        ArrayDeque<Integer> myDeque = new ArrayDeque<>();

        myDeque.push(1);
        System.out.println(myDeque);

        myDeque.offer(2);
        System.out.println(myDeque);

        myDeque.offer(2);
        System.out.println(myDeque);

        myDeque.offerFirst(3);
        System.out.println(myDeque);

        // Queue
        myDeque.add(4);
        System.out.println(myDeque);

        myDeque.addFirst(5);
        System.out.println(myDeque);

        myDeque.addLast(6);
        System.out.println(myDeque);

        myDeque.remove(4);
        System.out.println(myDeque);

        System.out.println(myDeque.removeFirst());
        System.out.println(myDeque.removeLast());

        // if empty - return null
        System.out.println(myDeque.poll());
        System.out.println(myDeque.pollFirst());
        myDeque
    }

    public static void main(String[] args) {
        DemoDeque();
    }
}
