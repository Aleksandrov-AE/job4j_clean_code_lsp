package ru.job4j.ood.isp.menu;

public class Printer implements MenuPrinter{
    @Override
    public void print(Menu menu) {
        for (Menu.MenuItemInfo info : menu) {
            int depth = (int) info.getNumber().chars().filter(ch -> ch == '.').count();
            String indent = depth <= 1 ? "" : "----".repeat(depth - 1);
            System.out.println(indent + info.getNumber() + " " + info.getName());
        }
    }
}
