public class Main {
    public static void main(String[] args) {
        Postomat postomat = new Postomat();
        Warehouse a = postomat.createPocket("Документы", 1, 1000);
        Warehouse b = postomat.createPocket("Книги", 3, 5000);

        if (a == null || b == null) {
            return;
        }

        Robotic robot = new Robotic("Робот", postomat);

        System.out.println("До изменений");
        System.out.println(a);
        System.out.println(b);

        System.out.println(robot.getName() + " сменил владельца: "
                + robot.changeOwner(a.getNum(), 1, 2));
        System.out.println("Попытка сменить владельца от имени прежнего: "
                + robot.changeOwner(a.getNum(), 1, 3));

        robot.changeSize(a.getNum(), 2, 4500);

        System.out.println("После изменений");
        System.out.println(a);
        System.out.println(b);
    }
}
