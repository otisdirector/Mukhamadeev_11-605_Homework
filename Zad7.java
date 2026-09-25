public class Zad7 {
    public static void main(String[] args) {
        int[] data = {-1, 5, 0, 32, 9, -3, 2 , 8, 11} ;
        int[] data2 = copyData(data);
        for (int i = 0; i < data2.length; i++){
            System.out.print(data2[i] + " ");
        }
    
    }
    public static int[] copyData(int[] array) {
        int[] data2 = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            data2[i] = array[i];
        }
        return data2;
    }

}
