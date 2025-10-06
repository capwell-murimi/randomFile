import java.util.*;
public class fibonacci{
    public static void fibbo(int num){
        int first = 0;
        int second = 1;

        for (int i = 0; i < num;i++){
            System.out.print(first +" ");
            int next = first+second;
            first = second;
            second = next;
        }
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");

        int num = scanner.nextInt();
        fibbo(num);

    }
}