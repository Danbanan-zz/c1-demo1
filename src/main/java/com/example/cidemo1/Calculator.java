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

    //Lots of decisions to make here on how to handle edge cases, maybe not use double, one options is big decimal and instead use big decimal etc
    public double divide(double a, double b)
    {
        return a / b;
    }

    public double square(double a)  //square is what you get when you multiply a number by itself
    {
        return a * a;
    }

    public double power(double a, double b)
    {
        return Math.pow(a, b); //(base, exponent)
    }

    public int iDivide(int a, int b)   //divide by zero to throw math exception because infinity and NaN are returned if i use double and this uses int so it throws exception
    {
        return a / b;
    }

    public int iAdd(int a, int b)
    {
        return a + b;
    }

            /*  template
    public double x(double a, double b)
    {
        return a operator b ;
    }
     */

}