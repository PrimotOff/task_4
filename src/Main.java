import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        while (true) {
            if (console.hasNextInt()) {
                int number = console.nextInt();
                System.out.println(nthMonotone(number));
                break;
            } else {
                System.out.println("Введите целое натуральное число");
                console.next();
            }
        }
    }
    public static boolean isMonotone(int n) {
        boolean incBoolean = true;
        boolean decBoolean = true;
        while (n > 9) {
            int i1 =  n % 10;
            int i2 = n % 100 / 10; // число левее
            if (i1 == i2) {
                return false;
            }
            if (i1 > i2) {
                decBoolean = false;
            }
            if (i1 < i2) {
                incBoolean = false;
            }
            if (!(decBoolean || incBoolean)) {
                return false;
            }
            n =  n / 10;
        }
        return true;
    }

    public static int nthMonotone(int n) {
        int index = 1;
        int number = 1;
        while (index != n) {
            number ++;
            if (isMonotone(number)) {
                index ++;
            }
        }
        return number;
    }

}