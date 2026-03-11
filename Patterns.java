
class Patterns{
    public static void main(String[] args) {
        int n=4;
        //1] star pattern
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.err.print("*");
                
        }
        System.out.println( );
        }
        System.out.println( );
        //2]innverted patter
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.err.print("*");
                
        }
        System.out.println( );
        }

        //3]Half pyramid pattern
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.err.print(j);
            }
            System.out.println();
        }

         System.out.println( );

        //Character patterns 
        char ch='A';
        for(int i=1;i<=n;i++){
            for(int chars=1;chars<=i;chars++){
                System.err.print(ch);
                ch++;
            }
            System.out.println();

        }
    }
}
