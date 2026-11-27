public class Zad5 {
    public static void main(String[] args) {
        System.out.println("Считаем результат...");

        int a = 10;
        int b = 20;
        int c = 30;
        int divider = 2;
        if (divider == 0) {

            System.out.println("Делить на ноль нельзя!");
            System.exit(0);
        }

        int sum = a + b + c;
        int average = sum / divider;

        System.out.println("Результат: " + (average + 10));
    }
}