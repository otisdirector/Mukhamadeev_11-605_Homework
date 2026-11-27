public class Zad4 {
    public static void main(String[] args) {
        int[] data = {7, -2, 9, 0};
        int id = 9;

        for (int i = 0; i < data.length; i++){
            if (id == data[i]){
                System.out.println(i);
                System.exit(0);
            }
            
        }
        System.out.println(-1);
    }
}
