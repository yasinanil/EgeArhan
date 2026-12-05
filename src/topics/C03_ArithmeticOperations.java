package topics;

public class C03_ArithmeticOperations {

    public static void main(String[] args) {

        int num1 = 14;
        int num2 = 2;

        System.out.println(num1 + num2);
        System.out.println(num1 - num2);
        System.out.println(num1 * num2);
        System.out.println(num1 / num2);
        System.out.println(num1 % num2);
        System.out.println(num1 % 10);
        System.out.println(num1 % 3);
        //Two int values divided together always produce an int — Java truncates (chops off) the decimal, it never rounds.
        System.out.println(num1 / 4);
        //System.out.println(num1 / 0);//ArithmeticException: / by zero => Run Time Exception
        System.out.println(num1 / 0.0);//Infinity -> Since one of the dividers is double, it won't give RTE.(No exception)
        System.out.println(6 + 4 * 2 - 8 / 4 + 7);
        System.out.println((6 + 4) * (2 - 8) / 4 + 7);

        //Casting: Making a Value "Look Like" Another Type: Casting forces the compiler to treat a value as another type — just for that expression. It has higher precedence than arithmetic operators (but lower than parentheses).
        int n1 = 5;
        int n2 = 2;

        //When int and double used in a math operation result will be double because double is larger data type.
        System.out.println((double) n1 / n2 + 4);//6.5
        System.out.println(n1 / (double) n2 + 4);//6.5
        System.out.println((double) (n1 / n2) + 4);//6.0
        System.out.println(n1 / n2 + (double) 4);//6.0

        int price = (int) 5.8;//Explicitly Narrowing
        System.out.println(price);
        double p = 5;//Auto Widening
        System.out.println(p);

        //Shortcut operators:
        int num = 6;

        num += 4;//num = num + 4;
        num += 2;
        num -= 7;
        num *= 3;
        num /= 5;
        num %= 2;

        num++;//num +=1; //num = num + 1;
        num++;
        num--;
        System.out.println("num = " + num);

        //Pre/Post-Increment/Decrement:
        int n = 4;
        System.out.println(n++);//post increment/decrement: First do action, then increse/decrease
        //pre increment/decrement: First increse/decrease then do action
        System.out.println("n = " + n);//5
        System.out.println(++n + 4 + --n + n++);
        System.out.println("n = " + n);//6

    }

}
