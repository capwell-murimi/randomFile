import java.util.*;


public class FraudDetection{
    public static boolean isFraud(int[] transaction, int suspicious){
    Set<Integer> seen = new HashSet<>();
    for (int t: transaction){
        int needed = suspicious - t;
        if(seen.contains(needed)){
            return true;
        }
        seen.add(t);
    }
    return false;
}

public static void main(String[] args){
        int[] transactions = {100000,50000,20000,50000};
        System.out.println(isFraud(transactions,100000));
    }
}
