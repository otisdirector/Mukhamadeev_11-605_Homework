public class Zad4 {
    public static void main(String[] args) {
        int currentYear = 2026;
        int jumpYears = Integer.parseInt(args[0]); 
        int destination = 0;
        if (jumpYears > 0) {
            destination = currentYear + jumpYears;
        } else {
            destination = currentYear;
        }

        System.out.println("Вы прибыли в " + destination + " год!");

        int speed = Integer.parseInt(args[1]);
        int lightSpeed = 300_000_000;
        long energy = (long) speed * lightSpeed; 
        
        System.out.println("Потрачено энергии: " + energy);
    }
}