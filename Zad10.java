public class Zad10 {
    public static void main(String[] args) {
        int[] data = {-1, 5, 32, 9, -3, 2 , 8, 11} ;
        int[] data2 = rmv(data, 5);
        for (int i = 0; i < data2.length; i++){
            System.out.print(data2[i] + " ");
        }
    
    }
    public static int[] rmv(int[] array, int id) {
        int[] array2 = new int[array.length - 1];
        int c = 0;
        for (int i = 0; i < array.length; i++) {
            if (i != id) {
                array2[c] = array[i];
                c += 1;
            }
        }
        return array2;
    }

}
