public class Zad1 {

    public static void main(String[] args) {
        startApp();
    }

    public static void ArrayFixer() {
        System.out.println("Инициализация системы...");
    }

    
    public static void startApp() {
        int[] currentData = {10, 20, 30};
        int[] backupData = {10, 20, 30};

        System.out.println("Проверка резервной копии:");
        if (isEqual(backupData, currentData)) { //раньше проверялось являются ли они ссылками на одно и то же
            System.out.println("Данные совпадают. Резервная копия актуальна.");
        } else {
            System.out.println("Внимание! Данные рассинхронизированы.");
        }

        int[] multipliers = new int[5]; 
        System.out.println("Подготовка коэффициентов завершена.");

        System.out.println("Умножение текущих данных...");
        for (int i = 0; i < currentData.length; i++) { //выход за пределы массива если ставим =
            currentData[i] = currentData[i] * 2;
        }

        int totalSum = 0; //переменной не присвоили значение 
        for (int i = 0; i < currentData.length; i++) {
            totalSum = totalSum + currentData[i];
        }
        System.out.println("Общая сумма после умножения: " + totalSum);

        System.out.println("Размер обработанного массива: " + currentData.length);
    }

    public static boolean isEqual(int[] array1, int[] array2) {

        if (array1.length == array2.length) {
            for (int i = 0; i < array1.length; i++) {
                if (array1[i] != array2[i]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}