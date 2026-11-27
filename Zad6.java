public class Zad6 {
    public static void main(String[] args) {
        char s = args[0].charAt(0);
        int k = Integer.parseInt(args[1]);
        
        int res = s ^ k;
        res = res << 1;
        
        System.out.println((char) res);
    }

}