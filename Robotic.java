public class Robotic {
    private final String name;
    private final Postomat postomat;

    public Robotic(String name, Postomat postomat) {
        this.name = name;
        this.postomat = postomat;
    }

    public String getName() {
        return name;
    }

    public boolean changeOwner(int num, int from, int to) {
        Warehouse pocket = postomat.findPocket(num);
        if (pocket == null || pocket.getOwner() != from || to <= 0 || from == to) {
            return false;
        }
        pocket.changeOwner(to);
        return true;
    }

    public boolean changeSize(int num, int owner, int size) {
        Warehouse pocket = postomat.findPocket(num);
        if (pocket == null || pocket.getOwner() != owner || size < 0) {
            return false;
        }
        pocket.setSize(size);
        return true;
    }
}
