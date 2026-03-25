package ru.job4j.ood.isp.menu;

import java.util.Iterator;

public class Printer implements MenuPrinter {
    @Override
    public void print(Menu menu) {
        Iterator<Menu.MenuItemInfo> iterator = menu.iterator();
        Menu.MenuItemInfo menuItemInfo;

        while (iterator.hasNext()) {
            StringBuilder stringBuilder = new StringBuilder();
            menuItemInfo = iterator.next();
            String number = menuItemInfo.getNumber();
            String name = menuItemInfo.getName();
            int count = countDots(menuItemInfo.getNumber());
            for (int i = 1; count > i; i++) {
                stringBuilder.append("----");
            }
            stringBuilder.append(number);
            stringBuilder.append(" ");
            stringBuilder.append(name);
            System.out.println(stringBuilder.toString());
        }
    }

    public static int countDots(String str) {
        if (str == null) return 0;
        int count = 0;
        for (char c : str.toCharArray()) {
            if (c == '.') {
                count++;
            }
        }
        return count;
    }
}
