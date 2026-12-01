# Calculator Testing TODO

## Tests to add

- [ ] Add test cases for every calculator method: `add`, `subtract`, `multiply`, and `divide`.
- [ ] Include decimal calculations and use an assertion tolerance (delta), for example `assertEquals(expected, actual, 1e-9)`, where floating-point rounding can affect the result.
- [ ] Test values outside the finite `double` range: adding `Double.MAX_VALUE` to itself returns positive infinity in Java. Decide whether the calculator should allow that result or treat overflow as an error, then test the chosen behavior.
- [ ] Decide how division by zero should work. Java `double` division returns infinity for a nonzero value divided by `0.0`, and `NaN` for `0.0 / 0.0`; alternatively, the calculator could reject a zero divisor and test for an `ArithmeticException` with `assertThrows`.
- [ ] Correct the existing addition case `-1,-1,0` to expect `-2` (or keep it failing only if intentionally using it to observe a test failure).

## Notes

- `CalculatorTest` is a unit test: it creates a `Calculator` directly and checks its arithmetic without starting Spring.
- `CiDemo1ApplicationTests` is a Spring integration/context smoke test: `@SpringBootTest` starts the Spring application context, and `contextLoads()` checks that it starts successfully.
- `Double.MIN_VALUE` is the smallest positive `double`, not the most negative value; use `-Double.MAX_VALUE` for the negative finite boundary.

## Thoughts on usability of these checks

//These overflow and infinity and rounding point error... are they useful checks? its not testing the calculator in fact most of these are testing the java math implementation and that is already testsed by the java guys. I get it these are examples for us to practice with and try out things. What are they useful for then if not for checking math. If someone messes up the code, i.e. add(a,b,){return 3;} Bigger java updates where they change some math edge cases might be caught. Sometimes there known bugs in the programming language that we use workarounds for and this might catch when they fix the bugs.