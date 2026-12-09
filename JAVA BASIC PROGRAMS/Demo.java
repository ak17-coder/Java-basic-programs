import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Demo
{
    // 1. Using ArrayList
    public static ArrayList<String> getCommonNames(
        ArrayList<String> l1, ArrayList<String> l2)
    {
        ArrayList<String> commonNames = new ArrayList<>();

        for (String name : l1)
        {
            if (l2.contains(name))
            {
                commonNames.add(name);
            }
        }

        return commonNames;
    }


    // 2. Using HashSet
    public static ArrayList<String> getCommonNamesHashSet(
        ArrayList<String> l1, ArrayList<String> l2)
    {
        ArrayList<String> commonNames = new ArrayList<>();

        HashSet<String> listNamesSet = new HashSet<>();

        // Store list1 names in HashSet
        for (String name : l1)
        {
            listNamesSet.add(name.toLowerCase());
        }

        // Search names from list2
        for (String name : l2)
        {
            if (listNamesSet.contains(name.toLowerCase()))
            {
                commonNames.add(name);
            }
        }

        return commonNames;
    }


    // 3. Using HashMap
    public static ArrayList<String> getCommonNamesHashMap(
        ArrayList<String> l1, ArrayList<String> l2)
    {
        ArrayList<String> commonNames = new ArrayList<>();

        HashMap<String, Integer> listNamesHashMap = new HashMap<>();

        // Store list1 names in HashMap
        for (String name : l1)
        {
            listNamesHashMap.put(name.toLowerCase(), 1);
        }

        // Search names from list2
        for (String name : l2)
        {
            if (listNamesHashMap.containsKey(name.toLowerCase()))
            {
                commonNames.add(name);
            }
        }

        return commonNames;
    }


    // Main method
    public static void main(String[] args)
    {
        ArrayList<String> list1 = new ArrayList<>();

        list1.add("Anirudh");
        list1.add("anirudh");
        list1.add("Virat");
        list1.add("Rohith");
        list1.add("Srivardhan");
        list1.add("Mahendra");

        ArrayList<String> list2 = new ArrayList<>();

        list2.add("abhijeet");
        list2.add("Aditya");
        list2.add("Rohith");
        list2.add("Abhijeet");
        list2.add("Mahendra");
        list2.add("Anirudh");


        // Calling ArrayList method
        System.out.println("ArrayList: "
            + getCommonNames(list1, list2));

        // Calling HashSet method
        System.out.println("HashSet: "
            + getCommonNamesHashSet(list1, list2));

        // Calling HashMap method
        System.out.println("HashMap: "
            + getCommonNamesHashMap(list1, list2));
    }
}
