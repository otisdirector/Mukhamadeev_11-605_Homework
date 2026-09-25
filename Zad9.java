public class Zad9 {
    public static void main(String[] args) {
        int[] data = {-1, 5, 32, 9, -3, 2 , 8, 11} ;
        int[] data2 = rvrs(data);
        for (int i = 0; i < data2.length; i++){
            System.out.print(data2[i] + " ");
        }
    
    }
    public static int[] rvrs(int[] array) {
        
        for (int i = 0; i < array.length / 2; i++) {
            int temp = array[i];
            array[i] = array[array.length - 1 - i];
            array[array.length - 1 - i] = temp;
        }
        return array;
    }

}
