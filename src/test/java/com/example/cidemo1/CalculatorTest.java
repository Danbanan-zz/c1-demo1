package com.example.cidemo1;  //always first before imports

import org.junit.jupiter.params.ParameterizedTest;

import org.junit.jupiter.params.provider.CsvSource;

import org.junit.jupiter.api.*; //imports the classes in the org.junit.jupiter.api package

import static org.junit.jupiter.api.Assertions.*; //imports the Assertions class' static members(includes methods) so I can write asserEquals() instead of Assertions.assertEquals()

//testcomment 2

class CalculatorTest
{

    private Calculator calc; //declared here because otherwise limited to the scope of setup()

    @BeforeEach  //makes this method run before each method with the @Test/@ParameterizedTest/@RepeatedTest/@TestTemplate annotation
    void setUp()
    {
        calc = new Calculator(); //initializes a new instance, named calc, of Calculator for each test
    }

    /* old test case done before I saw that parameterized tests for junit is a thing. Benefits are less verbose code and when looping over an array with values to insert into the testcase this will show a 1 test for each array and also less code sine parameterized test annotation handles the looping over the array. Also console output is more verbose and useful. For the commented test below I could add prints to console for each loop printing what got added, what the result was and what we expected, but it's almost all there with parameterized test, also if a test fails it doesn't abort the looping.
    @Test
    void add()
    {
        double[][] tCases =
        {
                {1,3,4},
                {0,5,5},
                {-1,1,0}
        };    //confusing that it uses {} for array initialization makes it harder to scan code when looking for methods
        //to access: tCases[0][0] gives 1, tCases[0] gives double[1,3,4]
        //when doing python courses on boot.dev I saw they did their unit tests like this, putting stuff in array and looping over the check, so trying it out here. Limitation is that for any input to add() that isn't a double I need to create a new test method, I assume

        for (double[] tc : tCases)  //for each in loop, was confused by the syntax, used to python,   ":" means "in"
        {
            double result = calc.add(tc[0], tc[1]);

            assertEquals(tc[2], result);   //params: expected and actual and the third is string for messages(optional)
        }
    }
    */

    @ParameterizedTest
    @CsvSource
    ({
        //"a,b,expected"
        "1,3,4",        // add ints
        "3.5,99,102.5", // add decimals
        "0,5,5",        // add with zero
        "0.0,5,5",      // add with decimal zero, it makes 0 into 0.0 automatically(when it inserts it into double a) so this isn't technically needed but in case anything changes this might maybe be good to have, unsure
        "0,-1, -1",     // neg add with zero
        "-5,6,1",       // add past zero
        "-5.5,6,0.5",   // add with decimal past zero
        "-5,-3,-8",     // neg add
        "1,-1,0",       // output zero
        "-1,-1,0",      // should fail, should be -2
        "0.1,0.2,0.3",   // deltas fixes floating point error its becomes 0.300000004 something
        "1.7976931348623157E308,1,1.7976931348623157E308",  //it cant represent such a small step at such big numbers(exponents) so it rounds to the same value
        "1.7976931348623157E308,1.7976931348623157E308,Infinity",  //overflow
        "hej,då,hejdå",  //test to see what happens with strings added to a double method, expected to fail

    })
    void addTests(double a, double b, double expected)
    {
        double actual = calc.add(a, b);
        assertEquals(expected, actual, 1e-9); //1e-9 (tolerance, how exact does the answer need to be) is an all round value and not good for all tests as they get close to 0 or for very large results. For our purposes and to not get completely bogged down we are going with 1e-9
        //System.out.printf("Actual value was %f%n", actual); //not needed, junit outputs actual value if it fails, and it doesn't when it passes since actual and expected are the same then.
    }


    @ParameterizedTest
    @CsvSource
            ({
                    //"a,b,expected"
                    "5,3,2",        // sub ints
                    "0.3,0.2,0.1", // sub decimals floating point error 0.09999999999999998
                    "5,0,5",        // sub with zero
                    "0.0,5,-5",      // sub with decimal zero, it makes 0 into 0.0 automatically(when it inserts it into double a) so this isn't technically needed but in case anything changes this might maybe be good to have, unsure
                    "0,-1, 1",     // neg sub with zero
                    "-5,6,-11",       // sub past zero
                    "-5.5,6,-11.5",   // sub with decimal past zero
                    "-5,-3,-2",     // neg sub
                    "-1,-1,0",       // output zero
                    "-10,-5,-5",      // neg sub neg
                    "3,3,1",         // make it fail
                    "-1.7976931348623157E308,1,-1.7976931348623157E308",  //it cant represent such a small step at such big numbers(exponents) so it rounds to the same value
                    "-1.7976931348623157E308,1.7976931348623157E308,-Infinity",  //overflow
            })
    void subtractTests(double a, double b, double expected)
    {
        double actual = calc.subtract(a, b);
        assertEquals(expected, actual, 1e-9 );
    }


    @ParameterizedTest
    @CsvSource
            ({
                    //"a,b,expected"
                    "1,3,3",        //  mult by 1
                    "2,11,22",      //   mult
                    "0,5,0",        //    mult by 0
                    "0.0,-5,-0",      // mult 0 with neg   negative 0? same as 0 it's just a java thing, 0 == -0
                    "0.1,3, 0.3",    //   floating point error  0.30000000000000004
                    "5,-6,-30",       // mult pos with neg
                    "-5,-5,25",   // mult neg with neg
                    "-1.7976931348623157E308,3,-Infinity",     // overflow
                    "1.7976931348623157E308,1.1,Infinity",       // overflow
                    "-2,-1,2",      // mult by 1 neg
                    "3,3,6",        //  should fail
            })
    void multiplyTests(double a, double b, double expected)
    {
        double actual = calc.multiply(a, b);
        assertEquals(expected, actual, 1e-9);
    }


    @ParameterizedTest
    @CsvSource
            ({
                    //"a,b,expected"
                    "4,2,2",        // divide even
                    "3,2,1.5",      // divide odd
                    "0,2,0",        // divide zero with x
                    "0.1,2,0.05",   // divide decimal
                    "-2,2,-1",      // divide even neg nbr
                    "-9,2,-4.5",    // divide odd neg nbr
                    "1,3,0.3333333333333333", // infinite decimals
                    "-10,3,-3.3333333333333333",// infinite neg decimals
                    "10,0,Infinity",     // divide by zero positive infinity
                    "-1,0,-Infinity",     // divide by zero negative infinity
                    "0,0,NaN",      // divide by zero, not a number (if ints instead of integer, then throws exception in java)
                    "0,10,0",     // zero divide by >0
                    "1,4.9E-324,Infinity",    // 1/Double.MIN_VALUE=overflow(Infinity)
                    "3,3,6",         // should fail
            })
    void divideTests(double a, double b, double expected)
    {
        double actual = calc.divide(a, b);
        assertEquals(expected, actual, 1e-9);
    }

    @ParameterizedTest
    @CsvSource
            ({
                    //"a,b,"
                    "5,0",  // no expected value as this is handled in assertThrows
            })
    void divideZeroExceptionTests(int a, int b)
    {
        assertThrows( ArithmeticException.class, () -> calc.divideZeroException(a, b) );
        //calc.divideZeroException is passed as lambda, that means that it doesn't execute the code when preparing the
        // method arguments,it passes the code as is, otherwise the code in the method would run and throw an exception
        // before assertThrows is entered. In other words the code execution is deferred until there is a callback to it
    }

    @ParameterizedTest
    @CsvSource
        ({
        "2, 4",        // square even
        "3, 9",        // square odd
        "0, 0",        // square zero
        "-5, 25",      // square negative
        "1.5, 2.25",   // square decimal
        "-1.5, 2.25",  // square negative decimal
        "1.7976931348623157E154, 3.2317006071311006E308",  // overflow
        "-1.7976931348623157E154,Infinity", // negative turns to positive overflow
        })
    void squareTests(double a, double expected)
    {
        double actual = calc.square(a);
        assertEquals(expected, actual, 1e-9);
    }

    @ParameterizedTest
    @CsvSource
        ({   //"a, b, actual",
                "0, 0, 1",      //0 to the power of 0, is 1 because when used in formulas it changes nothing 1 * x = x, we don't want it to multiply by zero when it is in reality nothing and ruin the thing
                "1, 0, 1",      //same as above but different  1 multiplied zero times is still 1
                "0, -1, Infinity",   //infinity
                "2, 0, 1",      //same as above
                "0, 2, 0",
                "1, 1, 1",     // 1
                "2, 8, 256",  // byte
                "-2, 8, 256",  // byte neg base
                "-2, -8, 0.00390625",    // 1/256
                "1.5, 2, 2.25",         //dec
                "-1.5, 2, 2.25",        //dec
                "1.5, -2, 0.4444444444444444",  //dec
                "-10, 0.5, NaN",
                "10, 308, 1.0E308",     // large nbr go brrrrrr
                "10, 309, Infinity",    // overflow
                "-10, 309, -Infinity",  // odd exponent overflow
                "-10, 310, Infinity",   // even exponent overflow
                "10,-324,0",        // rounding error down to zero
        })
    void powerTests(double a, double b, double expected)
    {
        double actual = calc.power(a, b);
        assertEquals(expected, actual, 1e-9);
    }
}





