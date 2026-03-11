import java.util.Scanner;
class array3{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int [n];
        int count=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int right =arr[0];
        int left =arr[n-1];
        int temp=0;
        for(int i=0;i<n;i++){
            right=temp;
            left=right;
            right=left;

        }
    }
}
