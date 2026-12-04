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
            res = "Отклонено: " + reason;
        }
        return type + ", сумма: " + id + " id " + sum + " руб., от: " + from
                + ", кому: " + to + ", " + res;
    }

    public boolean getSuccess() {
        return this.success;
    }
}
