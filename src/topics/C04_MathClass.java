package topics;

public class C04_MathClass {

    public static void main(String[] args) {

        //Math.abs(x) — x an int	an int: absolute value of x:
        int abs1 = Math.abs(-15);
        System.out.println("abs1 = " + abs1);

        //Math.abs(x) — x a double	a double: absolute value of x
        System.out.println(Math.abs(-15.9));
        System.out.println(Math.abs(5.9));

        //Math.pow(base, exp)	a double: base raised to exp
        System.out.println(Math.pow(3, 4));
        System.out.println(Math.pow(2, 5));
        System.out.println(Math.pow(10, 3));
        System.out.println(Math.pow(0.5, -3));

        //Math.sqrt(x)	a double: square root of x
        System.out.println(Math.sqrt(25));
        System.out.println(Math.sqrt(10000));
        System.out.println(Math.sqrt(-1));//NaN

        //Type code to calculate hypotenuse:
        double leg1 = 5;
        double leg2 = 12;
        double hypotenuse = Math.sqrt(Math.pow(leg1, 2) + Math.pow(leg2, 2));
        System.out.println(hypotenuse);

        //Math.random()	a random double in [0, 1)
        System.out.println(Math.random());
        System.out.println(Math.random() * 10);
        System.out.println((int) (Math.random() * 10));//[0 - 9]
        System.out.println((int) (Math.random() * 10 + 1));//[1, 10]

        //Type code to roll dice:
        System.out.println((int) (Math.random() * 6) + 1);

        //Type code to get random numbers between 100 - 150:
        System.out.println((int) (Math.random() * 51 + 100));//[100, 150]

        //Type code to get random 0s and 1s:
        System.out.println((int) (Math.random() * 2));

        //Type code to calculate circle's perimeter:
        int radius = 4;
        System.out.println(2 * Math.PI * radius);

    }

}
