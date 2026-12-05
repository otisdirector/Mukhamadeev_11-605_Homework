public class Warehouse {
    private final String name;
    private final int num;
    private int owner;
    private int size;

    Warehouse(String name, int owner, int num, int size) {
        this.name = name;
        this.owner = owner;
        this.num = num;
        this.size = size;
    }

    public int getOwner() {
        return owner;
    }

    public int getNum() {
        return num;
    }

    public int getSize() {
        return size;
    }

    void changeOwner(int to) {
        if (to <= 0) {
            throw new IllegalArgumentException("Номер владельца должен быть положительным");
        }
        owner = to;
    }

    void setSize(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Вес не может быть отрицательным");
        }
        this.size = size;
    }

    @Override
    public String toString() {
        return name + " " + num + " | Владелец: " + owner
                + " | Вес: " + size + " г";
    }
}
