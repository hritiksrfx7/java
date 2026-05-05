import java.util.Scanner;

class Test
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Enter size of arr");
         int n = sc.nextInt();
        int[] arr = new int[n];
        sc.close();
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
}