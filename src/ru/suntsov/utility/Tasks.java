package ru.suntsov.utility;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ru.suntsov.classes.*;
import ru.suntsov.geometry.*;

public class Tasks {

    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";

    private static <T>void Task1BoxFunc(Box<T> b){
        System.out.println("\nИз коробки достали " + b.take());
    }

    public static void Task1(){
        boolean running = true;
        Box<Integer> box = new Box<>();
        while (running) { 
            System.out.println(GREEN + "\n1) - Задание 1 - 1" + RESET);
            System.out.println("\n" + box);
            System.out.println("\n1) - Добавить число в коробку");
            System.out.println("2) - Забрать число из коробки");
            int user_choice;
            do { 
                user_choice = Getters.getInt(GREEN + "Введите номер действия (от 1 до 2) или 0 для выхода"+ RESET);
            } while (user_choice > 2 || user_choice < 0);
            switch (user_choice) {
                case 1:
                    try{
                        box.put(Getters.getInt(GREEN + "Введите число для коробки"+ RESET));
                    } 
                    catch(IllegalStateException e){
                        System.out.println(RED + "Ошибка ввода - " + e + RESET);
                    }                      
                    break;
                case 2:
                    try{
                        Task1BoxFunc(box);
                    } 
                    catch(IllegalStateException e){
                        System.out.println(RED + "Ошибка ввода - " + e + RESET);
                    }                      
                    break;
                default:
                    running = false;
            }
        } 
    }

    private static <T>void Task2VaultFunc(Vault<T> vault, T alt){
        System.out.println("\nИз Хранилища достали " + vault.getObject(alt));
    }

    public static void Task2(){        
    boolean running = true;
    Vault<Integer> intVault = null;
    Vault<String> strVault = null;
    int activeType = 0;

    while (running) {
        System.out.println(GREEN + "\n2) - Задание 1 - 2\n" + RESET);
        if (activeType == 0) System.out.println(RED + "Хранилище не создано" + RESET);
        else if (activeType == 1) System.out.println(intVault + " | Integer");
        else System.out.println(strVault + " | String");

        System.out.println("\n1) - Создать хранилище");
        System.out.println("2) - Извлечь значение из хранилища");
        System.out.println("3) - Удалить хранилище");

        int user_choice;
        do {
            user_choice = Getters.getInt(GREEN + "Введите номер действия (от 1 до 3) или 0 для выхода" + RESET);
        } while (user_choice > 3 || user_choice < 0);

        switch (user_choice) {
            case 1:
                int typeChoice;
                do {
                    typeChoice = Getters.getInt(GREEN + "Выберите тип хранилища (1 - Integer | 2 - String)" + RESET);
                } while (typeChoice < 1 || typeChoice > 2);

                int isNullChoice;
                do {
                    isNullChoice = Getters.getInt(GREEN + "Положить null? (1 - Да | 2 - Ввести значение)" + RESET);
                } while (isNullChoice < 1 || isNullChoice > 2);

                if (typeChoice == 1) {
                    Integer val;
                    if(isNullChoice == 1) val = null;
                    else val = Getters.getInt(GREEN + "Введите int значение" + RESET);
                    intVault = new Vault<>(val);
                    strVault = null;
                    activeType = 1;
                } else {
                    String val;
                    if(isNullChoice == 1) val = null;
                    else val = Getters.getString(GREEN + "Введите string значение" + RESET);
                    strVault = new Vault<>(val);
                    intVault = null;
                    activeType = 2;
                }
                break;

            case 2:
                if (activeType == 1) {
                    int alt = Getters.getInt(GREEN + "Введите альтернативное int значение" + RESET);
                    Task2VaultFunc(intVault, alt);
                } else if (activeType == 2) {
                    String alt = Getters.getString(GREEN + "Введите альтернативное String значение" + RESET);
                    Task2VaultFunc(strVault, alt);
                } else {
                    System.out.println(RED + "Хранилища не существует" + RESET);
                }
                break;

            case 3:
                intVault = null;
                strVault = null;
                activeType = 0;
                break;

            default:
                running = false;
            }
        }
    }

    private static void Task3PutPointInABox(Box<? super PointExtended> box){
        box.put(new PointExtended(Getters.getInt(GREEN + "Введите X координату"+ RESET), 
        Getters.getInt(GREEN + "Введите Y координату"+ RESET), 
        Getters.getInt(GREEN + "Введите Z координату"+ RESET)));
    }


    public static void Task3(){
        boolean running = true;
        Box<PointExtended> box3D = new Box<>();
        Box<Point> box2D = new Box<>();
        Box<Object> box = new Box<>();
        while (running) { 
            System.out.println(GREEN + "\n1) - Задание 2 - 3" + RESET);
            System.out.println("\n1 - Коробка для 3D точек: " + box3D);
            System.out.println("2 - Коробка для 2D точек: " + box2D);
            System.out.println("3 - Коробка для объектов: " + box);
            System.out.println("\n1) - Положить точку в коробку");
            System.out.println("2) - Забрать точку из коробки");
            int user_choice, user_choice2;
            do { 
                user_choice = Getters.getInt(GREEN + "Введите номер действия (от 1 до 2) или 0 для выхода"+ RESET);
            } while (user_choice > 2 || user_choice < 0);
            switch (user_choice) {
                case 1:
                    do { 
                        user_choice2 = Getters.getInt(GREEN + "Введите номер коробки (от 1 до 3)"+ RESET);
                    } while (user_choice2 > 3 || user_choice2 < 1);                   

                    try{
                        if (user_choice2 == 1) Task3PutPointInABox(box3D);
                        else if (user_choice2 == 2) Task3PutPointInABox(box2D);
                        else Task3PutPointInABox(box);
                    } 
                    catch(IllegalStateException e){
                        System.out.println(RED + "Ошибка ввода - " + e + RESET);
                    }                      
                    break;
                case 2:
                    do { 
                        user_choice2 = Getters.getInt(GREEN + "Введите номер коробки (от 1 до 3)"+ RESET);
                    } while (user_choice2 > 3 || user_choice2 < 1);                   

                    try{
                        if (user_choice2 == 1) System.out.println("\nИз коробки 1 достали: " + box3D.take());
                        else if (user_choice2 == 2)  System.out.println("\nИз коробки 2 достали: " + box2D.take());
                        else  System.out.println("\nИз коробки 3 достали: " + box.take());
                    } 
                    catch(IllegalStateException e){
                        System.out.println(RED + "Ошибка ввода - " + e + RESET);
                    }                      
                    break;
                default:
                    running = false;
            }
        } 
    }

    public static <T, P> List<P> Task4ListTransform(List<T> list, Function<T, P> function){
        List<P> result = new ArrayList<>();

        for (T obj: list){
            result.add(function.apply(obj));
        }

        return result;
    }

    public static void Task4(){
        System.out.println(GREEN + "\n4) - Задание 3 - 1" + RESET);
        
        List<String> strings = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");

        List<Integer> lengths = Task4ListTransform(strings, x -> x.length());
        System.out.println("1 - Исходные строки: " + strings);
        System.out.println("Длины строк: " + lengths);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);

        List<Integer> abs = Task4ListTransform(numbers, x -> Math.abs(x));
        System.out.println("\n2 - Исходные числа: " + numbers);
        System.out.println("Модули чисел: " + abs);

        List<int[]> arrs = new ArrayList<>();
        arrs.add(new int[]{10, 58, -3});
        arrs.add(new int[]{-10, -20, -350});
        arrs.add(new int[]{42, 80, 18, 99});

        List<Integer> maxValues = Task4ListTransform(arrs, arr -> {
            int max = arr[0];
            for (int val : arr) {
                if (val > max) max = val;
            }
            return max;
        }
        );

        System.out.print("\n3 - Исходные массивы: ");
        for (int[] arr : arrs) {
            System.out.print("\n[");
            for(int elem : arr){
                System.out.print(elem + " ");
            }
            System.out.print("]");
        }
        System.out.println("\n\nМаксимумы массивов: " + maxValues);
    }

    public static <T> List<T> Task5ListFiter(List<T> list, Filter<T> filter){
        List<T> result = new ArrayList<>();

        for (T obj: list){
            if(filter.test(obj)) result.add(obj);
        }

        return result;
    }

    public static void Task5(){
        System.out.println(GREEN + "\n5) - Задание 3 - 2" + RESET);
        
        List<String> strings = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");

        List<String> filteredStrings = Task5ListFiter(strings, x -> x.length() >= 3);
        System.out.println("1 - Исходные строки: " + strings);
        System.out.println("Отфильтрованные строки: " + filteredStrings);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);

        List<Integer> negative = Task5ListFiter(numbers, x -> x <= 0);
        System.out.println("\n2 - Исходные числа: " + numbers);
        System.out.println("Отрицательные числа: " + negative);

        List<int[]> arrs = new ArrayList<>();
        arrs.add(new int[]{10, 58, -3});
        arrs.add(new int[]{-10, -20, -350});
        arrs.add(new int[]{42, 80, 18, 99});

        List<int[]> new_arrs = Task5ListFiter(arrs, arr -> {
            for (int val : arr) {
                if (val > 0) return false;
            }
            return true;
        }
        );

        System.out.print("\n\n3 - Исходные массивы: ");
        for (int[] arr : arrs) {
            System.out.print("\n[");
            for(int elem : arr){
                System.out.print(elem + " ");
            }
            System.out.print("]");
        }


        System.out.println("\n\n3 - Отфильтрованные массивы: ");
        for (int[] arr : new_arrs) {
            System.out.print("\n[");
            for(int elem : arr){
                System.out.print(elem + " ");
            }
             System.out.print("]");
        }
    }

    public static <T> T Task6ListShortener(List<T> list, T alt, Shorten<T> shortener){
        T result = alt;

        if(list != null){
            for (T obj: list){
                result = shortener.shorten(result, obj);
            }
        }

        return result;
    }

    public static void Task6(){
        
        System.out.println(GREEN + "\n6) - Задание 3 - 3" + RESET);
        
        List<String> strings = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");

        String sum_string = Task6ListShortener(strings, "", (x,y) -> x+y);
        System.out.println("1 - Исходные строки: " + strings);
        System.out.println("Итоговая строка: " + sum_string);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);

        Integer summ = Task6ListShortener(numbers, 0, (x,y) -> x+y);
        System.out.println("\n2 - Исходные числа: " + numbers);
        System.out.println("Сумма чисел: " + summ);

        List<List<Integer>> main_list = new ArrayList<>();
        List<Integer> sub1 = new ArrayList<>();
        sub1.add(120);
        sub1.add(220);
        sub1.add(320);
        sub1.add(420);
        main_list.add(sub1);

        List<Integer> sub2 = new ArrayList<>();
        sub2.add(1);
        sub2.add(2);
        sub2.add(3);
        sub2.add(4);
        sub2.add(5);
        sub2.add(6);        
        main_list.add(sub2);

        List<Integer> sizes = Task4ListTransform(main_list, x -> x.size());
        Integer total_elements = Task6ListShortener(sizes, 0, (x, y) -> x + y);

        System.out.println("\n3 - Вложенные списки: " + main_list);
        System.out.println("Общее количество элементов: " + total_elements);
    }

    public static <T, P> P Task7CollectionCreate(List<T> list, CollectionCreator<P> creator , CollectionAdd<P, T> adder){
        P result = creator.create();

        if(list != null){
            for (T obj: list){
                adder.add(result, obj);
            }
        }

        return result;
    }

    public static void Task7(){
        System.out.println(GREEN + "\n7) - Задание 3 - 4" + RESET);

        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(-3);
        numbers.add(7);

        List<List<Integer>> part_list = Task7CollectionCreate(numbers, 
        () ->  { 
            List<List<Integer>> lists = new ArrayList<>();
            lists.add(new ArrayList<>());
            lists.add(new ArrayList<>());
            return lists;
        },
        (x, y) -> {
            if(y > 0) x.get(0).add(y);
            else if(y < 0) x.get(1).add(y);

        }        
        );
        System.out.println("\n1 - Исходные числа: " + numbers);
        System.out.println("Положительные числа: " + part_list.get(0));
        System.out.println("Отрицательные числа: " + part_list.get(1));

        
        List<String> strings = new ArrayList<>();
        strings.add("qwerty");
        strings.add("asdfg");
        strings.add("zx");
        strings.add("qw");

        List<List<String>> sum_string = Task7CollectionCreate(strings, 
        () -> new ArrayList<>(), 
        (x,y) -> {
            for(List<String> arr: x){
                if(!arr.isEmpty() && arr.get(0).length() == y.length()){
                    arr.add(y);
                    return;
                }
            }
            List<String> neww = new ArrayList<>();
            neww.add(y);
            x.add(neww);
        }
        );
        System.out.println("\n2 - Исходные строки: " + strings);
        System.out.println("Новые группы строк: " + sum_string);

       
        List<String> strings2 = new ArrayList<>();
        strings2.add("qwerty");
        strings2.add("asdfg");
        strings2.add("qwerty");
        strings2.add("qw");

        Set<String> new_set = Task7CollectionCreate(strings2, 
        () -> new HashSet<>(), 
        (x,y) -> {
            x.add(y);
        }
        );

        System.out.println("\n3 - Исходные строки: " + strings2);
        System.out.println("Уникальный набор:   " + new_set);
    }

}