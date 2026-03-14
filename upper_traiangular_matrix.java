import java.util.Scanner;
public class upper_traiangular_matrix {
    public static void main(String[] args) 
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int [][]arr=new int[n][n];
		for(int i=0;i<n;i++){
		    for(int j=0;j<n;j++){
		        arr[i][j]=sc.nextInt();
		    }   
		}
		for(int i=0;i<n;i++){
		    for(int j=i;j<n;j++){
		        System.out.print(arr[i][j]+" ");
		    }
            System.out.println();
		}
        System.out.println();
        for(int i=0;i<n;i++){
            for(int j=i;j<=i;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        for(int i=0;i<n;i++){
            for(int j=0;j<=i;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
		 for(int i=n-1;i>=0;i--){
            for(int j=0;j<n-i;j++){
                System.out.print(arr[i][j]+" ");
                
            }
            System.out.println();
        }
		 for(int i=n-1;i>=0;i--){
            int k=i;
            for(int j=0;j<n-i;j++,k++){
                System.out.print(arr[k][j]+" ");
               
            }
            System.out.println();
        } 
	
	}
}


