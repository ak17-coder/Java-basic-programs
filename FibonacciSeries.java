
import java.util.Scanner;

class FibonacciSeries
{
    public static int fib(int n)
    {
        int arr[] = new int[n + 1];

        if(n == 0 || n == 1)
            return n;

        arr[0] = 0;
        arr[1] = 1;

        for(int i = 2; i < arr.length; i++)
        {
            arr[i] = arr[i - 1] + arr[i - 2];
        }

        return arr[n];
    }

    public static int climblingStairs(int n)
    {
        int arr[] = new int[n + 1];

        if(n < 0)
            System.out.println("Invalid input");

        if(n == 0 || n == 1)
            return n;

        arr[0] = 1;
        arr[1] = 1;

        for(int i = 2; i < arr.length; i++)
        {
            arr[i] = arr[i - 1] + arr[i - 2];
        }

        return arr[n];
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n");
        int n = sc.nextInt();


        int fib = fib(n);
        System.out.println(fib);

        int cs = climblingStairs(60000);
        System.out.println(cs);
    }
}