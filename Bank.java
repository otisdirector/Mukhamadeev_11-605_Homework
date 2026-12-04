public class Bank {
    private BankAccount[] accounts = new BankAccount[100];
    private PaymentOperation[] history = new PaymentOperation[100];
    private int nextNum = 0;
    private int nextId = 0;

    public BankAccount openAccount(String owner, long balance) {
        if (owner == null || owner.trim().equals("") || balance < 0) {
            System.out.println("Неверные данные счёта");
            return null;
        }

        BankAccount acc = new BankAccount(owner, nextNum, balance);
        

        if (accounts.length == nextNum) {
            BankAccount[] newAccounts = new BankAccount[accounts.length * 2];
            for (int i = 0; i < accounts.length; i++) {
                newAccounts[i] = accounts[i];
            }
            accounts = newAccounts;
        }
        
        accounts[nextNum] = acc;
        nextNum++;
        return acc;
    }

    public BankAccount findAccount(int num) {
        try {
            for (int i = 0; i < nextNum; i++) {
            BankAccount acc = accounts[i];
            if (acc.getNum() == num) {
                return acc;
            }
            }
            
        } catch (NullPointerException exception) {
            System.out.println("Пользователь банка не найден");
            return null;
        }
        return null;
    }

    private void addOperation(String type, long sum, int from, int to,
                                 boolean success, String reason) {
        
        PaymentOperation op = new PaymentOperation(type, nextId, sum, from, to, success, reason);
                                   
        if (history.length == nextId) {                            
            PaymentOperation[] newHistory = new PaymentOperation[history.length * 2];
            for (int i = 0; i < history.length; i++) {
                newHistory[i] = history[i];
            }
            history = newHistory;
        }

        history[nextId] = op;
        nextId++;
    }

    public boolean deposit(int num, long sum) {
        BankAccount acc = findAccount(num);
        if (acc == null || sum <= 0) {
            addOperation("Пополнение", sum, -1, num, false,
                    "Неверный счёт или сумма");
            return false;
        }
        
        acc.setBalance(acc.getBalance() + sum);
        addOperation("Пополнение", sum, -1, num, true, "");
        return true;
    }

    public boolean withdraw(int num, long sum) {
        BankAccount acc = findAccount(num);
        if (acc == null || sum <= 0) {
            addOperation("Снятие", sum, num, -1, false,
                    "Неверный счёт или сумма");
            return false;
        }
        if (sum > acc.getBalance()) {
            addOperation("Снятие", sum, num, -1, false,
                    "Недостаточно денег");
            return false;
        }
        try {
            acc.setBalance(acc.getBalance() - sum);
        } catch (IllegalArgumentException exception) {
            addOperation("Снятие", sum, num, -1, false,
                    "Недостаточно денег");
            return false;
        }
        addOperation("Снятие", sum, num, -1, true, "");
        return true;

    }

    public boolean transfer(int from, int to, long sum) {
        BankAccount a = findAccount(from);
        BankAccount b = findAccount(to);
        if (a == null || b == null || sum <= 0 || from == to) {
            addOperation("Перевод", sum, from, to, false,
                    "Неверные счета или сумма");
            return false;
        }
        if (sum > a.getBalance()) {
            addOperation("Перевод", sum, from, to, false,
                    "Недостаточно денег");
            return false;
        }
        
        long balance1 = a.getBalance() - sum;
        long balance2 = b.getBalance() + sum;

        try {
            a.setBalance(balance1);
        } catch (IllegalArgumentException exception) {
            addOperation("Перевод", sum, from, to, false,
                    "Недостаточно денег");
            return false;
        }
        
        b.setBalance(balance2);
        addOperation("Перевод", sum, from, to, true, "");
        return true;
    }

    public PaymentOperation[] getHistory() {
        return history;
    }
    public BankAccount[] getUsers() {
        return accounts;
    }   

}
