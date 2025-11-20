# Limits Calculator

A simple command-line Java application that calculates the approximate limit of a mathematical function as `x` approaches a given value.

## How It Works

This program provides a numerical approximation of the limit of a function. It works as follows:

1.  **Input Function**: The user is prompted to enter a mathematical function in terms of `x`. For example, `(x^2 - 4) / (x - 2)`.
2.  **Input Approach Value**: The user is then asked to enter the value that `x` approaches. For example, `2`.
3.  **Calculation**: To find the limit, the program evaluates the function at two points very close to the target value: one slightly to the left (`x - h`) and one slightly to the right (`x + h`), where `h` is a very small number (in this case, `1e-6`).
4.  **Result**: The average of these two results is calculated and presented as the approximate limit.

This method provides a good numerical estimate for the limit of the function at that point.

## Core Dependency: exp4j

This project relies on the **exp4j** library to parse and evaluate the mathematical expressions provided by the user. `exp4j` is a small, fast, and easy-to-use Java library for evaluating mathematical expressions at runtime. It implements Dijkstra's Shunting-yard algorithm to convert the expression to Reverse Polish Notation and then evaluates the result.

You can find more information about `exp4j` on its official website:
[**exp4j - A tiny math expression evaluator for the Java programming language**](https://www.objecthunter.net/exp4j/)

## How to Build and Run

### Prerequisites

*   Java Development Kit (JDK) 8 or higher
*   Apache Maven

### Steps

1.  **Clone the repository:**
    ```shell
    git clone https://github.com/rakhimzhankaztayev/limits-calculation.git
    cd limits-calculation
    ```

2.  **Compile the project using Maven:**
    ```shell
    mvn compile
    ```

3.  **Run the application:**
    ```shell
    mvn exec:java -Dexec.mainClass="main"
    ```

## Example Usage

Here is an example of calculating the limit of `f(x) = (x^2 - 4) / (x - 2)` as `x` approaches `2`. The expected answer is `4`.

```
Enter the function in terms of x (for example: (x^2-4)/(x-2)):
(x^2-4)/(x-2)
You entered function: (x^2-4)/(x-2)

Enter the value that x approaches (for example, 2):
2
You entered x approaches: 2.000000

Approximate limit of '(x^2-4)/(x-2)' as x approaches 2.000000 is: 4.000000

======
Answer is:
4.000000
======
```
