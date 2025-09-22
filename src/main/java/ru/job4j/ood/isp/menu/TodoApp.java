package ru.job4j.ood.isp.menu;

import java.util.Optional;
import java.util.Scanner;

/**
 * 6. Создайте простенький класс TodoApp. Этот класс будет представлять собой консольное приложение, которое позволяет:
 * Добавить элемент в корень меню;
 * Добавить элемент к родительскому элементу;
 * Вызвать действие, привязанное к пункту меню (действие можно сделать константой,
 * например, ActionDelete DEFAULT_ACTION = () -> System.out.println("Some action") и указывать при добавлении элемента в меню);
 * Вывести меню в консоль.
 */
public class TodoApp {
    private static final ActionDelegate DEFAULT_ACTION =
            () -> System.out.println("Some action");

    public static void main(String[] args) {
        Menu menu = new SimpleMenu();
        MenuPrinter printer = new Printer();
        Scanner scanner = new Scanner(System.in);

        boolean run = true;
        while (run) {
            System.out.println("\n==== TODO MENU ====");
            System.out.println("1. Добавить элемент в корень");
            System.out.println("2. Добавить элемент к родительскому элементу");
            System.out.println("3. Вызвать действие пункта");
            System.out.println("4. Вывести меню");
            System.out.println("0. Выход");
            System.out.print("Выберите: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "0": {
                    run = false;
                    break;
                }
                case "1": {
                    System.out.println("ВВедите имя элемента");
                    String name = scanner.nextLine();
                    if (menu.add(Menu.ROOT, name, DEFAULT_ACTION)) {
                        System.out.println(name + " добавлен в корень");
                    } else {
                        System.out.println(name + " такой элемент уже есть");
                    }
                    break;
                }
                case "2": {
                    System.out.println("Введите родительский элемент");
                    String parentName = scanner.nextLine();
                    System.out.println("ВВедите имя дочернего элемента");
                    String childName = scanner.nextLine();
                    if (menu.add(parentName, childName, DEFAULT_ACTION)) {
                        System.out.println(childName + " добавлен в корень");
                    } else {
                        System.out.println("Ошибка добавления");
                    }
                    break;
                }
                case "3": {
                    System.out.println("ВВедите имя элемента");
                    String name = scanner.nextLine();
                    Optional<Menu.MenuItemInfo> select = menu.select(name);
                    if (select.isPresent()) {
                        select.get().getActionDelegate().delegate();
                    } else {
                        System.out.println(name + " такого элемента нет");
                    }
                    break;
                }
                case "4": {
                    printer.print(menu);
                    break;
                }
            }
        }
    }
}

