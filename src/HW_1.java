import java.util.Scanner;

public class HW_1 {
    public static void main(String[] args) {
        String myHomeWork;
        final int NUM = 11;
        String word = "iLovePizza";
        System.out.println(myHomeWork = NUM + word);
        System.out.println(myHomeWork);
        System.out.println(NUM);
        System.out.println(word);
        if (NUM < 0) {
            System.out.println("Вы сохранили отрицательное число");
        }
        else if  (NUM > 0) {
            System.out.println("Вы сохранили положительное число");
        }
        else {
            System.out.println("вы сохранили ноль");
        }


        System.out.println("Введите ваше имя:");
        Scanner scanner1 = new Scanner (System.in);

        String name = scanner1.nextLine();
        System.out.println("Привет " + " " + name);
    }
}
//1
