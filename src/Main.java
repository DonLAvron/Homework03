//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int age = 20;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " +
                    age + " лет, то он совершеннолетий" + "\n");
        } else {
            System.out.println("Если возраст человека равен " +
                    age + " лет, он не достиг совершеннолетия," +
                    " нужно немного подождать" + "\n");
        }

            System.out.println("Задача 2");
        int temp = 3;
        if (temp < 5) {
            System.out.println("На улице холодно, нужно надеть шапку" +
                    "\n");
        } else {
            System.out.println("Сегодня тепло, можно идти без шапки" +
                     "\n");
        }

        System.out.println("Задача 3");
        int speed = 49;
        if (speed > 60) {
            System.out.println("Если скорость " + speed +
            " км/ч., то придется заплатить штраф" + "\n");
        } else {
            System.out.println("Если скорость " + speed +
                    " км/ч., то можно ездить спокойно" + "\n");
        }

        System.out.println("Задача 4");
        int age2 = 16;
        if (age2 >= 2 && age2 <= 6) {
            System.out.println("Если возраст человека равен " +
                    age2 + ", то ему нужно ходить в детский сад." +
                    "\n");
        }
        if (age2 >= 7 && age2 <= 17) {
            System.out.println("Если возраст человека равен " +
                     age2 + ", то ему нужно ходить в школу." +
                    "\n");
        }
        if (age2 >= 18 && age2 <= 24) {
            System.out.println("Если возраст человека равен " +
                     age2 + ", то ему нужно ходить в университет." +
                     "\n");
        }
        if (age2 > 24) {
            System.out.println("Если возраст человека равен " +
                     age2 + ", то ему нужно ходить на работу" +
                    " \n");
        }

        System.out.println("Задача 5");
        int age3 = 15;
        if (age3 < 5) {
            System.out.println("Если возраст ребенка равен " +
                     age3 + ", то ему нельзя кататься на аттракционе" +
                    "\n");
        }
        if (age3 > 5 && age3 <= 14) {
            System.out.println("Если возраст ребенка равен " +
                    age3 + ", то ему можно кататься на аттракционе " +
                    "в сопровождении взрослого " + "\n");
        }
        if (age3 > 14) {
            System.out.println("Если возраст ребенка " +
                    age3 + ", то ему можно кататься на аттракционе" +
                    " без сопровождения взрослого " + "\n");
        }

        System.out.println("Задача 6");
        int carriageCapacity = 102;
        int totalSeating = 60;
        int totalStanding = carriageCapacity - totalSeating;
        int totalPeople = 74;
        if (totalPeople < totalSeating) {
            System.out.println("В вагоне есть свободные сидячие и стоячие места" + "\n");
        } else {
            System.out.println("В вагоне есть свободные только стоячие места " +
                    "\n");
        }
        if (totalPeople >= carriageCapacity) {
            System.out.println("Свободных мест нет, вагон полностью забит " +
                     "\n");
        }

        System.out.println("Задача 7");
        int one = 31;
        int two = 54;
        int three = 79;
        if (one >= two && one >= three) {
            System.out.println("Большее число " + one + "\n");
        }
        else if (two >= one && two >= three) {
            System.out.println("Большее число " + two + "\n");
        }
        else {
            System.out.println("Большее число " + three + "\n");
        }








    }
}