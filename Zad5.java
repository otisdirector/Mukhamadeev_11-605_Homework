public class Zad5 {
    public static void main(String[] args) {
        int[] data = {-1, 5, 0, 9, -3} ;
        int c = 0;
        for (int i = 0; i < data.length; i++){
            if (data[i] > 0){
                c++;
            }
        }
        System.out.println(c);
    }
}
