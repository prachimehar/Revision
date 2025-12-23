package Mathematics;

public class ReverseString {
    static void main() {
        String s = "prachi";
        String rev = "";
        int n = s.length() - 1;

        for (int i = n; i >= 0; i--) {
            rev = rev + s.charAt(i);
        }

        System.out.println(rev);

        // String s = "prachi";
        //String rev = new StringBuilder(s).reverse().toString();
        //System.out.println(rev);

    }
}
