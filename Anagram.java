import java.util.HashMap;
public class Anagram
{
    public static boolean isAnagram(String s4, String s2)
    {
        boolean res = true;
        HashMap<Character, Integer> str1 = new HashMap<>();

        String s1 = s4.toLowerCase();
        for(int i = 0; i < s1.length(); i++)
        {
            char ch = s1.charAt(i);
            if(str1.containsKey(ch))
            {
                Integer cnt = str1.get(ch);
                cnt++;
                str1.put(ch, cnt);
            }

            else
                str1.put(ch, 1);
        }

        for(Character ch : str1.keySet())
        {
            System.out.println(ch + " " + str1.get(ch));
        }

        for(int i = 0; i < s2.length(); i++)
        {
            char ch = s2.charAt(i);
            if(!str1.containsKey(ch))
            {
                res = false;
                break;
            }

            else
            {
                Integer cnt = str1.get(ch);
                cnt--;
                str1.put(ch, cnt);
            }
        }

        for(Character ch : str1.keySet())
        {
            Integer cnt = str1.get(ch);
            if(cnt != 0)
            {
                res = false;
                break;
            }
        }
        return res;
    }
    public static void main(String[] args)
    {
        String s1 = "Listen";
        String s2 = "silent";
        boolean a = isAnagram(s1, s2);
        System.out.println(a);
    }
}
