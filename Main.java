import java.util.ArrayList;

class BankAccount {
    private final Bank bank;
    private final String owner;
    private final int num;
    private long balance;

    BankAccount(Bank bank, String owner, int num, long balance) {
        this.bank = bank;
        this.owner = owner;
        this.num = num;
        this.balance = balance;
    }

    public String getOwner() {
        return owner;
    }

    public int getNum() {
        return num;
    }

    public long getBalance() {
        synchronized (bank) {
            return balance;
        }
    }

    void setBalance(long balance) {
        synchronized (bank) {
            this.balance = balance;
        }
    }
}

class PaymentOperation {
    public final String type;
    public final long sum;
    public final int from;
    public final int to;
    public final boolean success;
    public final String reason;

    PaymentOperation(String type, long sum, int from, int to,
                     boolean success, String reason) {
        this.type = type;
        this.sum = sum;
        this.from = from;
        this.to = to;
        this.success = success;
        this.reason = reason;
    }

    public String toString() {
        String res;
        if (success) {
            res = "Успешно";
        } else {
            res = "Отклонено: " + reason;
        }
        return type + ", сумма: " + sum + " руб., от: " + from
                + ", кому: " + to + ", " + res;
    }
}

class Bank {
    private final ArrayList<BankAccount> accounts = new ArrayList<>();
    private final ArrayList<PaymentOperation> history = new ArrayList<>();
    private int nextNum = 1;

    public synchronized BankAccount openAccount(String owner, long balance) {
        if (owner == null || owner.trim().isEmpty() || balance < 0) {
            throw new IllegalArgumentException("Неверные данные счёта");
        }
        if (nextNum == Integer.MAX_VALUE) {
            throw new IllegalStateException("Номера закончились");
        }
        BankAccount acc = new BankAccount(this, owner, nextNum, balance);
        nextNum++;
        accounts.add(acc);
        return acc;
    }

    public synchronized BankAccount findAccount(int num) {
        for (BankAccount acc : accounts) {
            if (acc.getNum() == num) {
                return acc;
            }
        }
        return null;
    }

    private boolean addOperation(String type, long sum, int from, int to,
                                 boolean success, String reason) {
        history.add(new PaymentOperation(type, sum, from, to, success, reason));
        return success;
    }

    public synchronized boolean deposit(int num, long sum) {
        BankAccount acc = findAccount(num);
        if (acc == null || sum <= 0) {
            return addOperation("Пополнение", sum, 0, num, false,
                    "Неверный счёт или сумма");
        }
        if (acc.getBalance() > Long.MAX_VALUE - sum) {
            return addOperation("Пополнение", sum, 0, num, false,
                    "Слишком большая сумма");
        }
        acc.setBalance(acc.getBalance() + sum);
        return addOperation("Пополнение", sum, 0, num, true, "");
    }

    public synchronized boolean withdraw(int num, long sum) {
        BankAccount acc = findAccount(num);
        if (acc == null || sum <= 0) {
            return addOperation("Снятие", sum, num, 0, false,
                    "Неверный счёт или сумма");
        }
        if (sum > acc.getBalance()) {
            return addOperation("Снятие", sum, num, 0, false,
                    "Недостаточно денег");
        }
        acc.setBalance(acc.getBalance() - sum);
        return addOperation("Снятие", sum, num, 0, true, "");
    }

    public synchronized boolean transfer(int from, int to, long sum) {
        BankAccount a = findAccount(from);
        BankAccount b = findAccount(to);
        if (a == null || b == null || sum <= 0 || from == to) {
            return addOperation("Перевод", sum, from, to, false,
                    "Неверные счета или сумма");
        }
        if (sum > a.getBalance()) {
            return addOperation("Перевод", sum, from, to, false,
                    "Недостаточно денег");
        }
        if (b.getBalance() > Long.MAX_VALUE - sum) {
            return addOperation("Перевод", sum, from, to, false,
                    "Слишком большая сумма");
        }
        long balance1 = a.getBalance() - sum;
        long balance2 = b.getBalance() + sum;
        a.setBalance(balance1);
        b.setBalance(balance2);
        return addOperation("Перевод", sum, from, to, true, "");
    }

    public synchronized ArrayList<PaymentOperation> getHistory() {
        return new ArrayList<>(history);
    }
}

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        BankAccount a = bank.openAccount("Карим", 1000);
        BankAccount b = bank.openAccount("Артём", 500);
        bank.deposit(a.getNum(), 200);
        bank.withdraw(a.getNum(), 100);
        bank.transfer(a.getNum(), b.getNum(), 300);
        bank.transfer(a.getNum(), b.getNum(), 5000);
        bank.transfer(a.getNum(), a.getNum(), 100);
        bank.deposit(b.getNum(), -50);
        bank.withdraw(b.getNum(), 0);
        bank.transfer(a.getNum(), 999, 100);

        System.out.println(a.getOwner() + ": " + a.getBalance() + " руб.");
        System.out.println(b.getOwner() + ": " + b.getBalance() + " руб.");
        System.out.println("История операций:");
        for (PaymentOperation op : bank.getHistory()) {
            System.out.println(op);
        }
    }
}
