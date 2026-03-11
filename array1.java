//1] largest values 
import java.util.Scanner;

public class array1 {
    public static void main(String[] args) {
        int arr[]=new int[50];
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        int tmax=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            if (max<arr[i]){
                tmax=smax;
                smax=max;
                max=arr[i];
            }else if(arr[i]>smax&&arr[i]<max){
                tmax=smax;
                smax=arr[i];
            }else if(arr[i]>tmax&&arr[i]<smax){
                tmax=arr[i];
            }          
        }
        // for(int i=0;i<n;i++){
        //     if(arr[i]>smax&&arr[i]<max){
        //         smax=arr[i];
        //     }

        // }
        // for(int i=0;i<n;i++){
        //     if(tmax<arr[i]&&arr[i]<smax){
        //         tmax=arr[i];
        //     }

        // }
        System.out.println("largest value:"+max);
        System.out.println("Second largest value:"+smax);
        System.out.println("Thried largest value:"+tmax);
        //2]reverse array i]using temp 
        int [] temp =new int[n];
        int x=0;
        for(int i=n-1;i>=0;i--){ 
            temp[x]=arr[i];
            x++;
            //temp[(n-1)-i]=arr[i]; by calculation
            System.out.print(arr[i]);
        }
        System.out.println();
        for(int i=0;i<n;i++){
            System.out.print(temp[i]);
        }
        System.out.println();
        for(int i=0;i<n;i++){
            arr[i]=temp[i];
            System.out.print(arr[i]);
        }
        System.out.println();
        // ii]without temp using thried variable
        int right=0;
        int left=n-1;
        int t=0;
        for(int i=0;i<n/2;i++){
            t=arr[left];
            arr[left]=arr[right];
            arr[right]=t;
            left--;
            right++;
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }

}
}
