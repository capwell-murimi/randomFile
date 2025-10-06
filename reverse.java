import java.util.*;


public class reverse{
    public static String reversed(String original){
        String nyuma = "";
        for(int i = original.length() - 1; i>=0;i--){
            nyuma = nyuma + original.charAt(i);
        }

        if (original.equals(nyuma)){
            System.out.println("This is a palindrome");
        }
        else{
            System.out.println("This is not a palindrome");
        }

        return nyuma;
    }

    public static void main(String[] args){
       String nyuma =  reversed("madam");
       System.out.println(nyuma);
    }
}