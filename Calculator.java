public class Calculator {
    public static void main(String[] args) {
        int multiply1=multiply(3,4);
        int multiply2=multiply(5,7);
        int add1=add(multiply1,multiply2);
        int square1=square(add1);
        System.out.println("01. "+square1);

        int addA=add(4,7);
        int squareA=square(addA);

        int addB=add(8,3);
        int squareB=square(addB);

        int addC=add(squareA,squareB);
        System.out.println("02. "+addC);




    }
    public static int add(int a,int b){
        return a+b;
    }public static int multiply(int c,int d){
        return c*d;
    }public static int square(int e){
        return e*e;
    }

}
