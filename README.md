🚀 Java 8 Features

Java 8 (released in March 2014) is one of the most significant updates to the Java programming language.
It introduced functional programming features, new APIs, and performance improvements, making Java more modern and powerful.

🔑 Key Features of Java 8 - 

1️⃣. Lambda Expressions -
Enables writing code in a functional style.
Provides a clear and concise way to represent one-method interfaces (functional interfaces).

-----> Example:
(a, b) -> a + b

2️⃣. Functional Interfaces -
An interface with only one abstract method.
Annotated with @FunctionalInterface.

-----> Examples: Runnable, Callable, Comparator.

3️⃣. Streams API -
Introduced to process collections of objects in a functional and declarative way.
Supports operations like filter, map, reduce, collect.

-----> Example:
List<String> names = Arrays.asList("Java", "Python", "C++");
names.stream()
     .filter(n -> n.startsWith("J"))
     .forEach(System.out::println);

4️⃣. Default and Static Methods in Interfaces
Interfaces can now have method implementations using default and static keywords.
This helps in evolving APIs without breaking existing implementations.

5️⃣. Method References
Shorthand notation of a lambda expression to call a method.

-----> Example:
list.forEach(System.out::println);

6️⃣. Optional Class
A container object used to avoid NullPointerException.
Provides methods like isPresent(), ifPresent(), orElse().

7️⃣. New Date and Time API (java.time)
Replaces the old java.util.Date and Calendar classes.
Provides a modern, immutable, and thread-safe API.

-----> Example:
LocalDate today = LocalDate.now();
LocalDate nextWeek = today.plusWeeks(1);

8️⃣. Nashorn JavaScript Engine
A lightweight JavaScript engine integrated into Java.
Allows executing JavaScript code inside Java applications.

9️⃣. CompletableFuture (Concurrency Enhancements)
Introduced in java.util.concurrent package.
Provides an easy way to write asynchronous and non-blocking code.

🔟. Collectors (Stream Collectors)
Used to perform mutable reduction operations on streams.

-----> Example:
List<String> result = names.stream()
                           .map(String::toUpperCase)
                           .collect(Collectors.toList());

📌 Summary -
Java 8 introduced functional programming concepts, better APIs, and improved developer productivity.
It marked a big step towards making Java more concise, modern, and flexible.
