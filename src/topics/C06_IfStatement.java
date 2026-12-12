package topics;

public class C06_IfStatement {

    public static void main(String[] args) {

        //Check if a number is positive, negative or neutral:
        int number = 2;

        if (number > 0) System.out.println(number + " is positive");

        if (number < 0) System.out.println(number + " is negative");

        if (number == 0) System.out.println(number + " is neutral");

        //Type code to check if a number is even or odd:
        number = 7;
        if (number % 2 == 0) System.out.println(number + " is even");
        else System.out.println(number + " is odd");


        //Convert numeric grade to alphabetic:
        int grade = (int) (Math.random() * 101);
        System.out.println("grade = " + grade);

        if (grade > 100)
            System.out.println("Grade can not be greater than 100!");
        else if (grade < 0)
            System.out.println("Grade can not be less than 0!");
        else if (grade >= 90)
            System.out.println("A");
        else if (grade >= 80)
            System.out.println("B");
        else if (grade >= 70)
            System.out.println("C");
        else if (grade >= 60)
            System.out.println("D");
        else if (grade >= 50)
            System.out.println("E");
        else
            System.out.println("F");


    }

}
