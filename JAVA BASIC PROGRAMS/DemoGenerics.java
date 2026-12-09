
import java.util.ArrayList;
import java.util.HashMap;

public class DemoGenerics {

    public static void main(String[] args) {
        StackGenerics<Integer> mystack = new StackGenerics<>(10);
        mystack.push(5);
        mystack.push(6);
        System.out.println(mystack.peek());

        StackGenerics<String> myStackStr = new StackGenerics<>(10);
        myStackStr.push("algo");
        System.out.println(myStackStr.peek());

        Box<Integer> myBox = new Box<>(5);
        myBox.set(10);
        System.out.println(myBox.get());
        System.out.println(myBox.toString());

        Pair<String, Integer> myPair = new Pair<>("Anirudh", 17);
        System.out.println(myPair.toString());

        HashMap<String, Integer> myHashMap = new HashMap<>();
        myHashMap.put("ani", 017);
        System.out.println(myHashMap.toString());

        ArrayList<String> mArrayList = new ArrayList<>();
        m


    }
}
