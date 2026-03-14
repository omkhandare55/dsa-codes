import java.util.Scanner;

public class array_sum_of_row {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(),m=sc.nextInt();
        int [][]arr=new int [n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
            arr[i][j]=sc.nextInt();
        }
    }
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=0;j<m;j++){
                sum+=arr[i][j];
            }
            System.out.println("Row"+ i+1 +" "+ sum);
        }
    
    for(int i=0;i<m;i++){
            int sum1=0;
             int max=Integer.MAX_VALUE;
             int smax=Integer.MIN_VALUE;
            for(int j=0;j<n;j++){
                sum1+=arr[j][i];
               
                if(arr[j][i]>max){
                    max=arr[j][i];
                }
                
                else if(arr[j][i]>smax&&arr[j][i]<max){
                    smax=arr[j][i];
                }
            }
            System.out.println("Coloumn"+ i +" "+ sum1);
            System.out.println("Second maximum number is"+ i +" "+ smax);
            
        }
         int sumofboarder=0;
          for(int i=0;i<m;i++){
           
            for(int j=0;j<n;j++){
                if(i==0||i==n-1||j==0||j==m-1){
                sumofboarder+=arr[i][j];
            }
            }
            
            
        }
        System.out.println(sumofboarder);
        int diagonal=0;
          for(int i=0;i<m;i++){
           
            for(int j=0;j<n;j++){
                if(i==j){
                diagonal+=arr[i][j];
            }
            }
            
            
        }
      System.out.println(diagonal);
        //or
        int sum =0;
        int i=0,j=0;
        while(i<n){
            sum+=arr[i][j];
            System.err.println(arr[i][j]);
            i++;j++;
        }
        System.out.println(sum);
        //opposite daigonal
        int sum1=0;
          i=0; 
          j=n-1;
        while(i<n){
            sum1+=arr[i][j];
            System.err.println(arr[i][j]);
            i++;j--;
        }
        System.out.println(sum1);

    }
}
