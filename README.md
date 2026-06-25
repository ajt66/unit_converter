# Unit Converter

A simple unit converter to convert values to and from the available units of measurement.

---

## Tech Stack

* Backend
  * Java 21
  * [Maven](https://maven.apache.org/) - Dependency management
  * [Spring Boot](https://spring.io) - Framework
  * [Thymeleaf](https://www.thymeleaf.org/) - Server-side java template engine

* Frontend
  * HTML
  * CSS
  * JavaScript

---

# Usage

The converter can currently convert values for the following units :

* Length : millimeter, centimeter, meter, Kilometer, inch, foot, yard and mile
* Weight : milligram, gram, kilogram, ounce, pound and ton
* Temperature : Celsius, Fahrenheit and Kelvin

---

# Prerequisites

* Java 21 or higher
* Maven 3.5.14 or higher
* Internet connection and a browser

---
# Installation

## Through maven/maven wrapper

Run the following command in your terminal to run the application

```sh
./mvnw spring-boot:run
```
or
```sh
mvn spring-boot:run
```


Open your browser and go to the following URL 

```sh
http://localhost:8080/converter/
```

## Jar assembly

Run the following command in your terminal to assemble the jar file for the application

```sh
./mvnw clean package
```
or
```sh
mvn spring-boot:run
```

Run the following command in your terminal to launch the jar file

```sh
java -jar target/unit_converter-0.0.1-SNAPSHOT.jar
```

Open your browser and go to the following URL 

```sh
http://localhost:8080/converter
```

---
