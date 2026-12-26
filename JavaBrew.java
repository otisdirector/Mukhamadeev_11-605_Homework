import java.util.Scanner;
public class JavaBrew {
    static final int PRICE_ESPRESSO  = 150;
    static final int PRICE_AMERICANO = 170;
    static final int PRICE_CAPPUCCINO = 220;
    static final int PRICE_LATTE     = 250;
    static final int PRICE_TEA       = 120;

    static final String PROMO_CODE       = "JAVAFAN";
    static final int    DISCOUNT_PERCENT = 20;

    static final int MIN_PORTIONS = 1;
    static final int MAX_PORTIONS = 10;
    static final int BILL_STEP    = 10;

    static final int MENU_WIDTH = 22;    
    static final int LINE_WIDTH = 23;    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //меню
        System.out.println("===== Меню \"Java Brew\" =====");

        System.out.println(String.format("""
            %s %d руб.
            %s %d руб.
            %s %d руб.
            %s %d руб.
            %s %d руб.
            """, 
            withDots(1 + ". " + "Эспрессо", MENU_WIDTH), PRICE_ESPRESSO,
            withDots(2 + ". " + "Американо", MENU_WIDTH), PRICE_AMERICANO,
            withDots(3 + ". " + "Капучино", MENU_WIDTH), PRICE_CAPPUCCINO,
            withDots(4 + ". " + "Латте", MENU_WIDTH), PRICE_LATTE,
            withDots(5 + ". " + "Чай чёрный", MENU_WIDTH), PRICE_TEA
            ));

        System.out.println("============================");

        // выбор напитка
        System.out.print("Введите номер напитка: ");
        String choiceInput = scanner.hasNextLine() ? scanner.nextLine().trim() : "";

        int choice;
        try {
            choice = Integer.parseInt(choiceInput);
        } catch (NumberFormatException e) {
            choice = -1;
        }

        String drinkName;
        int drinkPrice;
        switch (choice) {
            case 1:  drinkName = "Эспрессо";   drinkPrice = PRICE_ESPRESSO;   break;
            case 2:  drinkName = "Американо";  drinkPrice = PRICE_AMERICANO;  break;
            case 3:  drinkName = "Капучино";   drinkPrice = PRICE_CAPPUCCINO; break;
            case 4:  drinkName = "Латте";      drinkPrice = PRICE_LATTE;      break;
            case 5:  drinkName = "Чай чёрный"; drinkPrice = PRICE_TEA;        break;
            default:
                System.out.println("Нет такой позиции в меню. Будем рады видеть вас снова!");
                return;
        }
        System.out.println("Вы выбрали: " + drinkName + "!");

        // колво порций
        System.out.print("Сколько порций приготовить? (от " + MIN_PORTIONS + " до " + MAX_PORTIONS + "): ");
        String qtyInput = scanner.hasNextLine() ? scanner.nextLine().trim() : "";

        if (!qtyInput.matches("[0-9]+")) { 
            System.out.println("Ошибка: нужно ввести целое число!");
            return;
        }
        int quantity = Integer.parseInt(qtyInput); 

        if (quantity > MAX_PORTIONS) {
            System.out.println("Терминал принимает не больше " + MAX_PORTIONS
                    + " порций");
            return;
        }
        if (quantity < MIN_PORTIONS) {
            System.out.println("Нужна хотя бы " + MIN_PORTIONS + " порция.");
            return;
        }

        int pretotal = drinkPrice * quantity;

        // промокод
        System.out.print("Введите промокод или Enter: ");
        String promoInput = scanner.hasNextLine() ? scanner.nextLine() : "";

        int discount = 0;
        if (promoInput.trim().equalsIgnoreCase(PROMO_CODE)) {
            discount = pretotal * DISCOUNT_PERCENT / 100;
            System.out.println("Промокод принят! Ваша скидка " + DISCOUNT_PERCENT + "%.");
        }

        int total = pretotal - discount;

        // оплата
        System.out.println("К оплате: " + total + " руб.");
        int paid = 0;
        while (paid < total) {
            System.out.print("Внесите купюру (сумма, кратная " + BILL_STEP + " руб.): ");
            String payInput = scanner.nextLine().trim();

            if (!payInput.matches("[0-9]+")) {
                System.out.println("Не получилось распознать сумму. Введите целое число.");
                continue;
            }

            int bill = Integer.parseInt(payInput);

            if (bill % BILL_STEP != 0) {
                System.out.println("Терминал принимает только купюры кратные " + BILL_STEP + " руб.");
                continue;
            }

            paid += bill;
            if (paid < total) {
                System.out.println("Принято " + bill + " руб. Осталось доплатить: " + (total - paid) + " руб.");
            }
        }

        int change = paid - total;

        // чек
        StringBuilder receipt = new StringBuilder();

        System.out.println(String.format(
            """
            ===== ЧЕК \"Java Brew\" =====
            %s %d руб.
            %s
            ---------------------------
            %s %d руб.
            %s %d руб.
            %s %d руб.
            ============================
            Спасибо за заказ! Ждём вас снова!
            """, 
            withDots(drinkName + " x " + quantity, LINE_WIDTH), pretotal,
            discount > 0 ? (String.format("%s -%d руб.%n", withDots("Промокод " + PROMO_CODE, LINE_WIDTH), discount)) : "",
            withDots("Итого:", LINE_WIDTH), total,
            withDots("Внесено:", LINE_WIDTH), paid,
            withDots("Сдача:", LINE_WIDTH), change
            ));


        System.out.println();
        System.out.println(receipt);

        scanner.close();
    }

    static String withDots(String label, int width) {
        StringBuilder sb = new StringBuilder(label).append(' ');
        while (sb.length() < width) {
            sb.append('.');
        }
        return sb.toString();
    }
}
