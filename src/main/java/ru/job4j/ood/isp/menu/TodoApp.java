package ru.job4j.ood.isp.menu;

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

    public static void main(String[] args) {
        boolean run = true;
        Menu firstMenu = new SimpleMenu();
        Menu secondMenu = new SimpleMenu();
        Printer printer = new Printer();
        ActionDelegate DEFAULT_ACTION = () -> System.out.println("Some action");
        firstMenu.add(firstMenu.ROOT, "Добавить элемент в корень меню", () -> {
            System.out.println("Введите название элемента:");
            Scanner scanner = new Scanner(System.in);
            String childName = scanner.nextLine();
            System.out.println(System.lineSeparator());
            secondMenu.add(secondMenu.ROOT, childName, DEFAULT_ACTION);
        });
        firstMenu.add(firstMenu.ROOT, "Добавить элемент к родительскому элементу", () -> {
            System.out.println("Введите название родительского элемента:");
            Scanner scanner = new Scanner(System.in);
            String parentName = scanner.nextLine();
            System.out.println("Введите название дочернего элемента:");
            String childName = scanner.nextLine();
            System.out.println(System.lineSeparator());
            secondMenu.add(parentName, childName, DEFAULT_ACTION);
        });
        firstMenu.add(firstMenu.ROOT, "Вызвать действие, привязанное к пункту меню", () -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Введите название элемента:");
            String itemName = scanner.nextLine();
            System.out.println(System.lineSeparator());
            secondMenu.select(itemName).get().getActionDelegate().delegate();
        });
        firstMenu.add(firstMenu.ROOT, "Вывести меню в консоль", () -> printer.print(secondMenu));
        firstMenu.add(firstMenu.ROOT, "Выход.", () -> System.out.println("Пока"));
        while (run) {
            printer.print(firstMenu);
            Scanner scanner = new Scanner(System.in);
            System.out.println("Введите название элемента:");
            String itemName = scanner.nextLine();
            firstMenu.select(itemName).get().getActionDelegate().delegate();
            if (itemName.equals("Выход.")) {
                break;
            }
        }
    }
}

