import java.util.*;

public class factorial{
    public static int  fact(int n){
        int factorial = 1;
        for (int i = 1; i<=n;i++){
            factorial = factorial * i;
            System.out.println("Factorial "+i+" is " + factorial);
        }
        return factorial;

    }

    public static void main(String[] args){
        int result = fact(10);
        System.out.println(result);
    }
}