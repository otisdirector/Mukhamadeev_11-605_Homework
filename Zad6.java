public class Zad6 {
    public static void main(String[] args) {
        int[] data = {-1, 5, 0, 32, 9, -3, 2 , 8, 11} ;
        System.out.println(countBonus(data));
    
    }
    public static int countBonus(int[] array) {
        int summ = 0;
        for (int i = 0; i < array.length; i++) {
            summ += array[i] * (1 - (array[i] & 1)); //проверяем первый бит числа 1 или 0, если число четное, то (array[i] & 1) выдаст 0, 1-0=1 значит плюсуем это число через += array[i] * (, если число нечетное, то 1-1 = 0, 0 на число = 0
        }
        return summ;
    }

}
