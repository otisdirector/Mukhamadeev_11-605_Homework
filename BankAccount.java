public class BankAccount {
    private final String owner;
    private final int num;
    private long balance;

    BankAccount(String owner, int num, long balance) {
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
        return balance;
    }

    void setBalance(long balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            throw new IllegalArgumentException("Баланс не может быть отрицательным");
        }

    }

    public String toString() {
        return "Владелец: " + owner + ", Айди: " + num + ", Баланс: " + balance ;
    }
}
