package com.example.cidemo1;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.*; //imports the classes in the org.junit.jupiter.api package

import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*; //imports the Assertions class' static members(includes methods) so I can write assertEquals() instead of Assertions.assertEquals()


class CalculatorWithLoggingTest
{
    private Calculator calc;

    private static final Logger logger = Logger.getLogger(CalculatorWithLoggingTest.class.getName());

     @BeforeEach
     void setup()
     {
         calc = new Calculator();
     }

    @ParameterizedTest
    @CsvSource
    ({
        "3,3,6",
        "shobboleth,3,6"
    })

    void iAddTests(int a, int b, int expected)
    {
        logger.info("Adderar " + a + " med " + b); //similar to `System.out.println` but has extra info attached automatically like time, severity etc see the .info after logger
        int actual = calc.iAdd(a, b);
        assertEquals(expected, actual);
    }




    @ParameterizedTest
    @CsvSource
    ({
        "7,2,3",
        "5,0,2"
    })

    void iDivideTests(int a, int b, int expected)
    {
        logger.info("Delar " + a + " med " + b);
        if (b == 0)
        {
            logger.severe("Divided by 0");
            throw new IllegalArgumentException("Divided by zero");
        }
        int actual = calc.iDivide(a, b);
        assertEquals(expected, actual);
    }
}
