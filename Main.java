public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        BankAccount a = bank.openAccount("Карим", 1000);
        BankAccount b = bank.openAccount("Артём", 500);
        BankAccount c = bank.openAccount("Артём2", 0);
        if (a == null || b == null || c == null) {
            return;
        }
        bank.deposit(a.getNum(), 200);
        bank.withdraw(a.getNum(), 100);
        bank.transfer(a.getNum(), b.getNum(), 300);
        bank.transfer(a.getNum(), b.getNum(), 5000);
        bank.transfer(a.getNum(), a.getNum(), 100);
        bank.deposit(b.getNum(), -50);
        bank.withdraw(b.getNum(), -1000);
        bank.transfer(a.getNum(), 999, 100);

        System.out.println(a.getOwner() + ": " + a.getBalance() + " руб.");
        System.out.println(b.getOwner() + ": " + b.getBalance() + " руб.");
        System.out.println("История операций:");
        PaymentOperation[] history = bank.getHistory();
        BankAccount[] accounts = bank.getUsers();
        for (int i = 0; i < history.length; i++) {
            if (history[i] == null) {
                continue;
            }
            PaymentOperation op = history[i];
            System.out.println(op.toString());
        }
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] == null) {
                continue;
            }
            BankAccount op = accounts[i];
            System.out.println(op.toString());

        }

        for (int i = 0; i < history.length; i++) {
            if (history[i] == null) {
                continue;
            }


            if (!history[i].getSuccess()) {
                PaymentOperation op = history[i];
                System.out.println(op.toString());
            }
        }
    }
}

