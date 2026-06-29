//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        // Task 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;

        System.out.println();
        System.out.println("--Task1--");
        System.out.println("dog = "+dog);
        System.out.println("cat = "+cat);
        System.out.println("paper = "+paper);

        // Task 2
        dog = dog + 4;
        cat = cat + 4;
        paper = paper + 4;

        System.out.println();
        System.out.println("--Task2--");
        System.out.println("dog + 4 = "+dog);
        System.out.println("cat + 4 = "+cat);
        System.out.println("paper + 4 = "+paper);

        // Task 3
        dog = dog - 3.5;
        cat = cat - 1.6;
        paper = paper - 7693;

        System.out.println();
        System.out.println("--Task3--");
        System.out.println("dog - 3.5 = "+dog);
        System.out.println("cat - 1.6 = "+cat);
        System.out.println("paper - 7693 = "+paper);

        // Task 4
        System.out.println();
        System.out.println("--Task4--");
        var friend = 19;
        System.out.println("friend = "+ friend);
        friend = friend +2;
        System.out.println("friend = "+ friend);
        friend = friend / 7;
        System.out.println("friend = "+ friend);

        // Task 5
        System.out.println();
        System.out.println("--Task5--");
        var frog = 3.5;
        System.out.println("frog = "+ frog);
        frog = frog * 10;
        System.out.println("frog = "+ frog);
        frog = frog / 3.5;
        System.out.println("frog = "+ frog);
        frog = frog + 4;
        System.out.println("frog = "+ frog);

        // Task 6
        var weight1 = 78.2;
        var weight2 = 82.7;
        System.out.println();
        System.out.println("--Task6--");
        var sum = weight1 + weight2;
        System.out.println("масса двух бойцов = "+ sum);
        var diff = Math.abs(weight1 - weight2);
        System.out.println("разница между массами бойцов = "+ diff);

        // Task 7
        System.out.println();
        System.out.println("--Task7--");
        var result = weight2 % weight1;
        System.out.println("остаток от деления = "+ result);

        // Task 8
        System.out.println();
        System.out.println("--Task8--");
        var timeAll = 640;
        var timePersonal = 8;
        var staff = timeAll / timePersonal;
        System.out.println("Всего работников в компании — " + staff + " человек.") ;

        staff = staff + 94 ;
        var timeAll2 = staff * timePersonal;
        System.out.println("Если в компании работает " + staff + " человека, то всего " + timeAll2 + " часа работы может быть поделено между сотрудниками.") ;

    }
}