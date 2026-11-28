package topics;

public class C02_Variables {

    public static void main(String[] args) {

        //int:	Whole numbers,	Positive, negative, or zero — no decimals. Range: −2,147,483,648 to 2,147,483,647
        int hisAge = 15;
        //int herAge = 15.0;
        int maxInt = 2147483647;
        System.out.println(maxInt + 1);
        int minInt = -2147483648;
        System.out.println(minInt - 1);

        //double:	Decimal numbers	Positive, negative, zero, or fractional — a far larger range than int
        double price = 123.4;
        price = 150;//double containers accept int values.
        double worldsPopulation = 8000000000.0;//You can not put the world's population into an int container, use double instead.

        //boolean:	true / false	Great for yes/no data — internally, true = 1 (or nonzero), false = 0
        boolean isStudent = false;
        boolean isGreater = 6 > 4;
        System.out.println(isGreater);
        System.out.println(1 == 6);

        //char:	A single character,	Written with single quotes: 'A'. Capital letters (65–90) all come before lowercase letters (97–122)
        char letter1 = 'T';
        char letter2 = 'O';
        char letter3 = 'M';
        System.out.println(letter1 + letter2 + letter3);//240 => Sum of ascii values
        System.out.println("Name: " + letter1 + letter2 + letter3);//Name: TOM


    }

}
