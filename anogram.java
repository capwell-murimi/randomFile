import java.util.*;
public class anogram {
    public static boolean anagram(String s1,String s2){
        char [] ss1 = s1.toCharArray();
        char [] ss2 = s2.toCharArray();

        Arrays.sort(ss1);
        Arrays.sort(ss2);

        if(Arrays.equals(ss1,ss2)){
            return true;
        }
        else{
            return false;
        }


    }

    public static void main(String [] args){
        Boolean result = anagram("silent","listen");
        System.out.println(result);
    }
}
