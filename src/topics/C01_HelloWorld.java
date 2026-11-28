package topics;

public class C01_HelloWorld {

    public static void main(String[] args) {

        //This is a single line comment

        /*
        This
        is
        a
        multiline
        comment
         */


        System.out.println("Hello World");//This code prints Hello World on console

        //Letters, digits, and underscores only — never a space
        //double my FriendsAge = 20;
        int herAge1 = 10;
        int herAge_1 = 10;

        //Cannot start with a digit
        //int 2ndNum = 67;

        //Should be a logical name tied to the data — side1, not s
        String myMothersName = "Mary";
        String n = "Mary";

        //Starts lowercase; each new word inside gets a capital letter (camelCase)
        int myFriendsAge = 20;//camelCase -> Choose this in Java
        int my_friends_age = 20; //snake_case

        //Can not be used keywords that was already taken by Java:
        //double void = 45.8;

        //Compile-time error: The compiler halts and refuses to translate your code — usually a syntax mistake. You get zero credit on the AP Exam if your response doesn't compile.
        //System.out.println(6+4) -> CTE: Missing semicolon

        //Run-time error: Not caught by the compiler — but the program crashes unexpectedly while running. Often the most embarrassing kind, because it looks fine until it isn't.
        //int division = 5/0; //-> RTE: Starts execution, but it stops in this line (ArithmeticException: / by zero)

        //Logical error: The program compiles and runs fine — but produces the wrong result. Like ordering dinner and getting a perfectly good dessert instead.
        System.out.println(6 + 4 == 11);

        System.out.print(6);
        System.out.println(5);

        //Escape Sequences: Quotation marks open and close a string — so how do you print an actual quotation mark? With a backslash.
        System.out.println("I \"love\" \\Java\\");
        System.out.println("Hello\nWorld\t!");

        //The Concatenation Operator: To mix text and numbers in one output statement, use + between them — but here, it doesn't mean "add."
        System.out.println("My Age: "    + 20);
        System.out.println("My Age: " + 20 + 5);
        System.out.println("My Age: " + (20 + 5));
        System.out.println(10 + 3 + " My Age: ");


    }


}
