package javaPack;

import java.util.ArrayList;

public class ToDoList {

    public static void main(String[] args)
    {
        ArrayList<String> chores = new ArrayList<>();

        chores.add("1 - Go home");
        chores.add("2 - Eat a snack");
        chores.add("3 - Check refrigerator");
        chores.add("4 - Start chores");
        chores.add("5 - Make and then eat dinner");
        chores.add("6 - Lounge around");
        chores.add("7 - Go to sleep");

        for (int i = 0; i <= chores.size() - 1; i++)
        {
            System.out.println(chores.get(i));
        }

        chores.set(3, "4 - Relax a bit more");
        System.out.println();

        for (int i = 0; i <= chores.size() - 1; i++)
        {
            System.out.println(chores.get(i));
        }

        chores.remove("5 - Eat dinner");
        chores.set(4, "5 - Order out for food");
        System.out.println();

        for (int i = 0; i <= chores.size() - 1; i++)
        {
            System.out.println(chores.get(i));
        }
    }
}