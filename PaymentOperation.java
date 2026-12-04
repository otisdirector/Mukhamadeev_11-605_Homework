public class PaymentOperation {
    public final String type;
    private final int id;
    public final long sum;
    public final int from;
    public final int to;
    public final boolean success;
    public final String reason;

    PaymentOperation(String type, int id, long sum, int from, int to,
                     boolean success, String reason) {
        this.type = type;
        this.id = id;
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
            res = "Отклонено: " + reason.toLowerCase(java.util.Locale.ROOT);
        }

        String text = type + " " + id + " | Сумма: " + sum + " руб.";
        if (from != -1) {
            text += " | Со счёта: " + from;
        }
        if (to != -1) {
            text += " | На счёт: " + to;
        }
        return text + " | " + res;
    }

    public boolean getSuccess() {
        return this.success;
    }
}
