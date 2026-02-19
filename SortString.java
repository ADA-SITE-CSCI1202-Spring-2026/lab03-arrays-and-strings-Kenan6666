import java.util.Arrays;

public class SortString {

    public static String sortString(String str) {
        char[] chars = str.toCharArray();  
        Arrays.sort(chars);                
        return new String(chars);          
    }

    public static void main(String[] args) {
        String text = "baku";
        System.out.println(sortString(text));  
    }
}
