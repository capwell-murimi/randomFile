
public class phoneValidator {
    public static boolean isValidKenyanNumber(String number) {
        return number.matches("^\\+2547\\d{8}$") ||
               number.matches("^07\\d{8}$") ||
               number.matches("^7\\d{8}$");
    }

    public static void main(String[] args) {
        String[] testNumbers = {"+254712345678", "0712345678", "712345678", "254712345678"};
        for (String n : testNumbers) {
            System.out.println(n + " -> " + isValidKenyanNumber(n));
        }
    }
}
