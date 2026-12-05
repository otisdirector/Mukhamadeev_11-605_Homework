public class Postomat {
    private Warehouse[] pockets = new Warehouse[100];
    private int nextNumPocket = 0;

    public Warehouse createPocket(int owner, int size) {
        return createPocket("Посылка", owner, size);
    }

    public Warehouse createPocket(String name, int owner, int size) {
        if (name == null || name.trim().isEmpty() || owner <= 0 || size < 0) {
            System.out.println("Неверные данные посылки");
            return null;
        }

        Warehouse pocket = new Warehouse(name, owner, nextNumPocket, size);

        if (pockets.length == nextNumPocket) {
            Warehouse[] newPockets = new Warehouse[pockets.length * 2];
            for (int i = 0; i < pockets.length; i++) {
                newPockets[i] = pockets[i];
            }
            pockets = newPockets;
        }

        pockets[nextNumPocket] = pocket;
        nextNumPocket++;
        return pocket;
    }

    public Warehouse findPocket(int num) {
        for (int i = 0; i < nextNumPocket; i++) {
            if (pockets[i].getNum() == num) {
                return pockets[i];
            }
        }
        return null;
    }
}
