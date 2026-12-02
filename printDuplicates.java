public class printDuplicates
{
    public static int[] printDuplicates(int arr[], int n)
    {

        int duplicateArray[] = new int[n + 1];
        for(int i = 0; i < arr.length; i++)
        {
            duplicateArray[arr[i]]++;
        }

        for(int i = 0; i < duplicateArray.length; i++)
        {
            if(duplicateArray[i] > 1)
            {
                duplicateArray[i] = i;
                System.out.print(duplicateArray[i] + " ");
            }
            else
                duplicateArray[i] = 0;
        }
        return duplicateArray;
    }

    public static void printDuplicatesWithBoolean(int arr[], int n)
    {

        boolean duplicateArray[] = new boolean[n + 1];
        for(int i = 0; i < n ; i++)
        {
            if(duplicateArray[arr[i]] == true)
                System.out.println(arr[i]);
            else
                duplicateArray[arr[i]] = true;
        }

    }

    public static void printDuplicatesWithNegFlag(int arr[], int n)
    {

        for(int i = 0; i < n; i++)
        {
            // Approach1 - Without Math.abs()
            // if(arr[i] < 0)
            // {
            //     System.out.println(arr[i] * - 1);
            //     continue;
            // }

            // if(arr[arr[i]] < 0)
            // {
            //     System.out.println(arr[i]);
            // }
            // else
            //     arr[arr[i]] = arr[arr[i]] * - 1;

            // Approach - With Math.abs()
            int index = Math.abs(arr[i]);

            if(arr[index] < 0)
                System.out.println(index);
            else
                arr[index] = -arr[index];
        }

    }

    public static void main(String[] args)
    {
        int arr[] = {3, 1, 2, 1, 3, 2};
        // int res[] = printDuplicates(arr, 5);
        // for(int i : res)
        //     System.out.println(i + " ");

        // printDuplicatesWithBoolean(arr, 7);
        printDuplicatesWithNegFlag(arr, 6);
    }
}
