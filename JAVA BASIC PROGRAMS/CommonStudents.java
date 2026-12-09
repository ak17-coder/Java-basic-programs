import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonStudents
{
    public static ArrayList<String> getCommonNames(ArrayList<String> l1, ArrayList<String> l2)
    {
        ArrayList<String> commonNames = new ArrayList<>();
        for(String name : l1)
            if(l2.contains(name))
                commonNames.add(name);

        return commonNames;
    }

    public static ArrayList<String> getCommonNamesFast(ArrayList<String> l1, ArrayList<String> l2)
    {
        ArrayList<String> commonNames = new ArrayList<>();

        HashSet<String> listNamesSet = new HashSet<>();
        for(String nameList1 : l1)
            listNamesSet.add(nameList1.toLowerCase());

        for(String nameList2 : l2)
        {
            if(listNamesSet.contains(nameList2.toLowerCase()))
                commonNames.add(nameList2);
        }
        return commonNames;
    }

    public static ArrayList<String> getCommonNamesSuperFast(ArrayList<String> l1, ArrayList<String> l2)
    {
        ArrayList<String> commonNames = new ArrayList<>();

        HashMap<String, Integer> listNamesHashMap = new HashMap<>();
        for(String nameList1 : l1)
            listNamesHashMap.put(nameList1.toLowerCase(), 1);

        for(String nameList2 : l2)
        {
            if(listNamesHashMap.containsKey(nameList2.toLowerCase()))
                commonNames.add(nameList2);
        }
        return commonNames;
    }


    public static void main(String[] args)
    {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Anirudh");
        list1.add("anirudh");
        list1.add("Virat");
        list1.add("Rohanth");
        list1.add("Srivardhan");
        list1.add("Mahadev");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Adarsh");
        list2.add("Aditya");
        list2.add("Rohanth");
        list2.add("Adarsh");
        list2.add("Mahadev");
        list2.add("Anirudh");

        ArrayList<String> res1 = getCommonNames(list1, list2);
        System.out.println("ArrayList : " + res1);

        ArrayList<String> res2 = getCommonNamesFast(list1, list2);
        System.out.println("HashSet : " + res2);

        ArrayList<String> res3 = getCommonNamesSuperFast(list1, list2);
        System.out.println("HashMap : " + res3);

    }
}
