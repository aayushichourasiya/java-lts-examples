# Java LTS examples

Article: [One Small Java Program, Written in Java 8, 11, 17, 21 and 25](https://medium.com/@aayushichourasiya/one-small-java-program-written-in-java-8-11-17-21-and-25-4b3e1a8dd0fa?sk=a3e22342b61571c81937fa46e4e136d2)

| Folder | File | Shows |
| --- | --- | --- |
| java8 | ShippingApp.java | lambdas, streams, Optional |
| java11 | ShippingApp.java | var, List.of, new String methods |
| java17 | ShippingApp.java | records, sealed interfaces, text blocks |
| java21 | ShippingApp.java | switch on types, record patterns |
| java21 | CourierCalls.java | normal threads vs virtual threads |
| java25 | PinningTest.java | run it on 21 and 25 and compare the time |
| java25 | Shipping.java | short main method, stream gatherers |

## Run

Use the JDK that matches the folder. For ShippingApp.java, in any folder:

```
javac ShippingApp.java
java ShippingApp
```

The other files run directly:

```
java CourierCalls.java
java PinningTest.java
java Shipping.java
```

For the pinning test, run PinningTest.java once with JDK 21 and once with JDK 25.
