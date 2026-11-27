public class Zad8 {
    public static void main(String[] args) {
        int[] data = {-1, 5, 0, 32, 9, -3, 2 , 8, 11} ;
        int[] data2 = sdvig(data);
        for (int i = 0; i < data2.length; i++){
            System.out.print(data2[i] + " ");
        }
    
    }
    public static int[] sdvig(int[] array) {
        int last = array[array.length - 1];
        for (int i = 0; i < array.length; i++) {
            int next = array[i];
            array[i] = last;
            last = next;
        }
        return array;
    }

}
