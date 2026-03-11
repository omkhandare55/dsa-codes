import java.util.Scanner;

public class arrayrotation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int [n];
        System.out.println("Enter number of rotations");
        int count=sc.nextInt();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter 1 for clockwise:");
        System.out.println("Enter 0 for Anti clockwise:");
        int x=sc.nextInt();
        if(x==1){
        //clock wise
        int first=arr[0];
        for(int i=1;i<n;i++){
            arr[i-1]=arr[i];
        }
        arr[n-1]=first;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }else{
        //anti clockwise
        int last=arr[n-1];
        for (int i=n-2;i>=0;i--){
            arr[i+1]=arr[i];
        }
        arr[0]=last;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
    }
}
}
