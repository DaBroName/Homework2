public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1:");
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println("Значение переменной dog = " + dog);
        System.out.println("Значение переменной cat = " + cat);
        System.out.println("Значение переменной paper = " + paper);

        System.out.println("Задача 2:");
        dog = dog + 4;
        cat = 3.6 + 4;
        paper = 763789 + 4;
        System.out.println("Новое значение переменной dog = " + dog);
        System.out.println("Новое значение переменной cat = " + cat);
        System.out.println("Новое значение переменной paper = " + paper);

        System.out.println("Задача 3:");
        dog = dog - 3.5;
        cat = 3.6 - 1.6;
        paper = 763789 - 7639;
        System.out.println("Новое значение переменной dog = " + dog);
        System.out.println("Новое значение переменной cat = " + cat);
        System.out.println("Новое значение переменной paper = " + paper);

        System.out.println("Задача 4:");
        var friend = 19;
        System.out.println(friend);
        friend = friend + 2;
        System.out.println(friend);
        friend = friend / 7;
        System.out.println(friend);

        System.out.println("Задача 5:");
        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 4;
        System.out.println(frog);

        System.out.println("Задача 6:");
        var massOfBoxer1 = 78.2;
        var massOfBoxer2 = 82.7;
        var totalBoxersMass = massOfBoxer1 + massOfBoxer2;
        System.out.println("Общая масса всех бойцов: " + totalBoxersMass);
        var massRaznitca = massOfBoxer2 - massOfBoxer1;
        System.out.println("Разницу между массами бойцов: " + massRaznitca);

        System.out.println("Задача 7:");
        var massOstatokOtDel = massOfBoxer2 % massOfBoxer1;
        System.out.println("Остаток от деления: " + massOstatokOtDel);

        System.out.println("Задача 8:");
        var workHours = 640;
        var workHoursSotrudnik = 8;
        var numberOfEmployees = workHours / workHoursSotrudnik;
        System.out.println("Всего работников в компании — " + numberOfEmployees + " человек");
        numberOfEmployees = numberOfEmployees + 94;
        workHours = numberOfEmployees * workHoursSotrudnik;
        System.out.println("Если в компании работает " + numberOfEmployees + " человек, то всего " + workHours + " часов работы может быть поделено между сотрудниками");
    }
}