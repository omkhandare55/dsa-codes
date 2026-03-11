class functions{
    public static void main(String[] args) {
        int a=5;
        int b=10;
        int sum = sum(a, b);
        System.out.println("sum is: "+sum);
        int t= factorial(a);

        System.out.println("factorial of a is: "+t);

        
    }
    public static int sum (int a,int b){
        int sum_ofab=a+b;
        return a+b;
        
  }
    public static int factorial(int n){
        int fact=1;
        if (n==0){
            System.out.println("1");
        }
        else{
            for (int i=1;i<=n;i++){
                fact=i*fact;
            }
        }
        return fact;
    }
}