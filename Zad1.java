public class Zad1{
	public static void main(String[] args){
	
    int summ = Integer.parseInt(args[0]);
	int rub = summ / 100;
	int kop = summ % 100;
	System.out.println(
		"Ваша сдача: " + rub + " руб. " + kop +
		 " коп."
		);

	}
} 