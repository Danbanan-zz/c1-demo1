package com.example.cidemo1;

//using double below since calculators can usually accept decimal numbers and its required for division anyways if you want to see the decimals as well. Can still divide integers but you wont get any decimals.

public class Calculator
{

    public double add(double a, double b)   //irl we would have some kind of check here to see that a valid doubleeger is entered before putting it in the add params. try?
    {
        return a + b;
    }

    public double subtract(double a, double b)
    {
        return a - b;
    }

    public double multiply(double a, double b)
    {
        return a * b;
    }

    //How should the calculator handle infinity/overflow results, and floating points rounding error and the follow up problem of Double.MIN_VALUE / 2.0 * 2.0 or 0.1 + 0.2 = 0.30000000000000004
    public double divide(double a, double b)
    {
        return a / b;
    }

    public int divideZeroException(int a, int b)   //divide by zero to throw math exception because infinity and NaN are returned if i use double
    {
        return a / b;
    }

    /*  template
    public double x(double a, double b)
    {
        return a operator b ;
    }
     */

}
