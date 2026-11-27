public class Zad2 {
    
    public static void main(String[] args) {

        int[] data = {7, -2, 9, 0};
        int min = 100000;
        for (int i = 0; i < data.length; i++) {
            if (data[i] < min) {
                min = data[i];
            }
        }
        System.out.println(min);
    }
}
