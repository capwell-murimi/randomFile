public class reverse2 {
    public static String reverse(String original){
        char[] s1 =  original.toCharArray();
        int left = 0;
        int right =s1.length-1;

        while(left<right){
            char temp = s1[left];
            s1[left] = s1[right];
            s1[right] = temp;
            left++;
            right--;
        }

        return new String(s1);
    }


    public static void main(String[] args){
        String nyuma = reverse("madam");
        System.out.println(nyuma);
    }
}
