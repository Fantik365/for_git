import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //дано число m , реврес числа
        Scanner sc = new Scanner(System. in);
        /* int n = Integer.MAX_VALUE - 100;
        long startTime = System.currentTimeMillis();

        int revers = 0;

        while (n > 0) {
            revers = revers * 10 + n % 10;
            n /= 10;
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Число=" +revers + " Время выполнения=" + (endTime - startTime) + "ms");

        int n2 = Integer.MAX_VALUE - 100;

        long startTimeStr = System.currentTimeMillis();
        String reverseStr = "";

        while (n2 > 0){
            reverseStr += (char) n2 % 10;
            n2 /= 10;
        }

        long endTimeStr = System.currentTimeMillis();
        System.out.println("Число=" +reverseStr + " Время выполнения=" + (endTimeStr - startTimeStr) + "ms");


        // найсти нок через нод
        int a = 48, b = 18;
        int nod = a;
        int x = a;
        int y = b;
        while (b != 0) {
            int temp = b;
            b = nod % b;
            nod = temp;
        }
        System.out.println(nod);
        System.out.println ((x * y) / nod);
        */
//        int max = 0;
//        for (int i = 1; i < 5000; i++){
//            if (i % 39 == 0){
//                max = i;
//
//            }
//        }
//        System.out.println(max);
//        int countMonth = 0;
//        int sum = 1200;
//        int answerA = 0;
//
//        while (true){
//            if ((long) (sum * 0.02 ) > 30.0); {
//                if (answerA == 0){
//                    answerA = countMonth;
//                }
//            }
//
//        }

        for (int i = 1; i <= 5; i++){
            for (int j = 1; j <= i; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }




        }
    }
