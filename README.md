# Java LTS examples

One small shipping program written in Java 8, 11, 17, 21 and 25. This is the code from my Medium article.

Article: TK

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
