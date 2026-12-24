package ru.suntsov.main;

import ru.suntsov.utility.*;

public class Main {

    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args)  {

        boolean running = true;
        while (running) { 
            System.out.print(GREEN + "\nГлавное меню" + RESET);
            System.out.print("\n1) - Задание 1 - 1");
            System.out.print("\n2) - Задание 1 - 2");
            System.out.print("\n3) - Задание 2 - 3");
            System.out.print("\n4) - Задание 3 - 1");
            System.out.print("\n5) - Задание 3 - 2");
            System.out.print("\n6) - Задание 3 - 3");
            System.out.print("\n7) - Задание 3 - 4");

            int user_choice;
            do { 
                user_choice = Getters.getInt("Введите номер задания (от 1 до 7) или 0 для выхода");
            } while (user_choice > 7 || user_choice < 0);

            switch (user_choice) {
                case 1:
                    Tasks.Task1();
                    break;
                case 2:
                    Tasks.Task2();
                    break;
                case 3:
                    Tasks.Task3();
                    break;
                case 4:
                    Tasks.Task4();
                    break;
                case 5:
                    Tasks.Task5();
                    break;
                case 6:
                    Tasks.Task6();
                    break;
                case 7:
                    Tasks.Task7();
                    break;
                default:
                    running = false;
            }
        }
           
        

    }
}