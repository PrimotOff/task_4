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

    public static int digitsGet(int n) {
        int numberDigits = 1;
        for (int i = 1000000; i > 1; i = i / 10) {
            if (((n % (i * 10)) / i) != 0 || numberDigits > 1) {
                numberDigits *= 10;
            }
        }
        return numberDigits;
    }

    public static boolean isMonotone(int n) {
        boolean incBoolean = true;
        boolean decBoolean = true;
        int numberDigits = digitsGet(n);
        for (int i = numberDigits / 10; i >= 1; i = i / 10) {
            int i1 = (n % (i * 100)) / (i * 10); // предыдущая цифра
            int i2 = (n % (i * 10)) / i; // эта цифра
            if (i1 == i2) {
                return false;
            }
            if (i1 > i2) {
                incBoolean = false;
            }
            if (i1 < i2) {
                decBoolean = false;
            }
            if (!incBoolean && !decBoolean) {
                break;
            }
        }
        return incBoolean || decBoolean;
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