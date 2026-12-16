import java.util.Scanner;

class ComplexNumber {
    double real;
    double imaginary;

    ComplexNumber(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    ComplexNumber add(ComplexNumber other) {
        return new ComplexNumber(real + other.real, imaginary + other.imaginary);
    }

    ComplexNumber subtract(ComplexNumber other) {
        return new ComplexNumber(real - other.real, imaginary - other.imaginary);
    }

    ComplexNumber multiply(ComplexNumber other) {
        double r = real * other.real - imaginary * other.imaginary;
        double i = real * other.imaginary + imaginary * other.real;
        return new ComplexNumber(r, i);
    }

    void display() {
        if (imaginary < 0) {
            System.out.println(real + " - " + Math.abs(imaginary) + "i");
        } else {
            System.out.println(real + " + " + imaginary + "i");
        }
    }
}

public class ComplexNumberOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter real and imaginary parts of first complex number: ");
        ComplexNumber first = new ComplexNumber(sc.nextDouble(), sc.nextDouble());

        System.out.print("Enter real and imaginary parts of second complex number: ");
        ComplexNumber second = new ComplexNumber(sc.nextDouble(), sc.nextDouble());

        System.out.print("First number: ");
        first.display();
        System.out.print("Second number: ");
        second.display();

        System.out.print("Addition: ");
        first.add(second).display();

        System.out.print("Subtraction (first - second): ");
        first.subtract(second).display();

        System.out.print("Multiplication: ");
        first.multiply(second).display();

        sc.close();
    }
}
