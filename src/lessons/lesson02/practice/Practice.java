package lessons.lesson02.practice;

import java.util.Scanner;

public class Practice {
    public static void main(String[] args) {

//        // Вывести числа от 1 до 100 (каждые 10 цифр в одну строку и каждую группу с новой строки).
//        for (int i = 1; i <= 100; i++){
//            System.out.print(i + " ");
//            if  (i % 10 == 0){
//                System.out.println();
//            }
//        }

//        // Сумма чисел от 1 до N (ввод N с клавиатуры).
//        Scanner input = new Scanner(System.in);
//        System.out.print("Введите число N, чтобы получить сумму от одного до N:");
//
//        int num = input.nextInt();
//        int sum = 0;
//
//        for (int i = 1; i <= num; i++){
//            sum += i;
//        }
//        System.out.println("Сумма чисел от 1 до N = " + sum);

//        // Произведение чисел от 1 до N (ввод N с клавиатуры).
//        Scanner input = new Scanner(System.in);
//        System.out.print("Введите число N, чтобы получить произведение от одного до N:");
//
//        int num = input.nextInt();
//        int mult = 1;
//
//        for (int i = 1; i <= num; i++){
//            mult *= i;
//        }
//        System.out.println("Произведение чисел от 1 до N = " + mult);

//        // Сумма четных чисел от 1 до N (ввод N с клавиатуры).
//        Scanner input = new Scanner(System.in);
//        System.out.print("Введите число N, чтобы получить сумму от одного до N:");
//
//        int num = input.nextInt();
//        int sum = 0;
//
//        for (int i = 1; i <= num; i++){
//            if(i % 2 == 0){
//                sum += i;
//            }
//        }
//        System.out.println("Сумма чисел от 1 до N = " + sum);

        // Сумма цифр числа (например, 1234 → 10).
        Scanner input = new Scanner(System.in);
        System.out.println("Введите число чтобы узнать сумму его цифр:");
        int num = input.nextInt();
        int sum = 0;

        while (num > 0) {
            int nextNum = num / 10;
            sum += num - nextNum * 10;
            num = nextNum;
        }
        System.out.println("Сумма цифр числа N = " + sum);
    }
}
