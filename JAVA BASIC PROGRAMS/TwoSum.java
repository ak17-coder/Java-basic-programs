import java.util.ArrayList;
import java.util.HashSet;

public class TwoSum
{
    public static ArrayList<Integer> printDuplicates(ArrayList<Integer> arr, int target)
    {
        ArrayList<Integer> a = new ArrayList<>();

        HashSet<Integer> h = new HashSet<>();

        for(int i : arr)
        {
            if(h.contains(i))
                a.add(i);
            h.add(i);
        }

        System.out.println(h);
        return a;

    }
    public static void main(String[] args)
    {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(3);
        arr.add(2);
        arr.add(1);
        arr.add(9);
        arr.add(2);

        ArrayList<Integer> res = printDuplicates(arr, 5);
        System.out.println(res);
    }
}
