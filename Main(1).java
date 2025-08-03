import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int number = s.nextInt();
        int count = 0;
        int number_first = number;
        do{
            number/=10;
            count++;
        }while(number>0);
        int half = count / 2;
        if(count % 2 == 0 && half !=0 ){//код работает только для вида 123321 а не 12321(так как это полностью не отзеркалено)
            int math = (int) Math.pow(10, half);
            int left = number_first / math;
            int right = number_first % math;
            int reversed = 0;
            while (right > 0) {
                reversed = reversed * 10 + (right % 10);
                right = right / 10;
            }
            if(reversed==left){
                System.out.println("Подходит");
            }
        }else{
            System.out.println("Не подходит");
        }

    }
}