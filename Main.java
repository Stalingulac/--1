import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Найти сумму и произведение цир числа введенного с клавиатуры
        //task1
        //Scanner s = new Scanner(System.in);
        //int number = s.nextInt();
        //int sum = 0;
        //int multiply =1;
        //do{
        //int digit = number % 10;
        //multiply *= digit % 10;
        //sum+= digit % 10;
        //number /= 10;
        //}while(number!=0);
        //System.out.println("сумма:"+ sum+" произведение: "+multiply);
        //}

        //Найти самую большую цифру числа, введенного с клавиатуры, а так же ее индекс
        //task2
//        Scanner s = new Scanner(System.in);
//        int number = s.nextInt();
//        int max = 0;
//        int index = 0;
//        int counter = 0;
//        do{
//            int digit = number % 10;
//            if(digit>max){
//                max = digit;
//                counter = index;
//            }
//            number /= 10;
//            index++;
//        } while (number>0);
//        System.out.println(max);
//        System.out.println(index-counter-1);
        //task3
        //Создайте программу,вычисляющую факториал натурального числа n,которое пользователь введет с клавиатуры
//        Scanner s = new Scanner(System.in);
//        int number= s.nextInt();
//        int total_number = 1;
//        for(int i=1;i<number;i++){
//            total_number *=i;
//        }
//        System.out.println(total_number*number);
        //task4
        //Выведите на экран первые 10 членов последовательности фибоначчи
//        int count = 10;
//        int a = 0;
//        int b = 1;
//        for (int i = 0;i<count;i++){
//            System.out.print(a + " ");
//            int sum = a + b;
//            a = b;
//            b = sum;
//        }
        //task6
        // счастливые билеты 123=321 в сумме
        int count = 0;
        for(int i = 0; i<999999;i++){
            int first = 0;
            int second = 0;
            int number = i;

            for (int j = 0; j < 3; j++) {
                first += number % 10;
                number /= 10;
            }

            for (int j = 0; j < 3; j++) {
                second += number % 10;
                number /= 10;
            }

            if (first == second) {
                count++;
            }
        }
        System.out.println(count);
    }
}
