import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();

        }
        int sum=0;
        int max=arr[0];
        int min=arr[0];

        for(int i=0; i<n; i++){
            sum+=arr[i];
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        double average=sum/arr.length;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr.length-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("Array :  "  );
        for(int j=0; j<arr.length; j++){
            System.out.println(arr[j]+" ");
        }
        System.out.println("sum :"+sum);
        System.out.println("max :"+max);
        System.out.println("min :"+min);
        System.out.println("average :"+average);

        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        // 5. Handle ArrayIndexOutOfBoundsException
        try {
            System.out.println("Accessing element: " + arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index out of bounds");
        }

        System.out.println("\n2D Array:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

    }
}