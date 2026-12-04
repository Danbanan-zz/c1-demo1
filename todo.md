# Calculator Testing TODO

## Todo week 2
[ x] add method square(double number) + tests with positive and negative nbrs
[ x] add method power(double base, double exponent) + tests with positive and negative nbrs

## Notes

- `CalculatorTest` is a unit test: it creates a `Calculator` directly and checks its arithmetic without starting Spring.
- `CiDemo1ApplicationTests` is a Spring integration/context smoke test: `@SpringBootTest` starts the Spring application context, and `contextLoads()` checks that it starts successfully.
- `Double.MIN_VALUE` is the smallest positive `double`, not the most negative value; use `-Double.MAX_VALUE` for the negative finite boundary.

## Thoughts on usability of these checks

//These overflow and infinity and rounding point error... are they useful checks? its not testing the calculator in fact most of these are testing the java math implementation and that is already testsed by the java guys. I get it these are examples for us to practice with and try out things. What are they useful for then if not for checking math. If someone messes up the code, i.e. add(a,b,){return 3;} Bigger java updates where they change some math edge cases might be caught. Sometimes there known bugs in the programming language that we use workarounds for and this might catch when they fix the bugs.