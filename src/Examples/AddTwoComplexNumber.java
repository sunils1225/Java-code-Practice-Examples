package Examples;

import java.util.Scanner;



	class Complex {
	    double real;
	    double imag;

	    // Constructor
	    Complex(double r, double i) {
	        this.real = r;
	        this.imag = i;
	    }

	    // Method to add two complex numbers
	    Complex add(Complex c) {
	        return new Complex(this.real + c.real, this.imag + c.imag);
	    }

	    // Display method
	    void display() {
	        System.out.println(this.real + " + " + this.imag + "i");
	    }
	}

	public class AddTwoComplexNumber {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input for first complex number
	        System.out.print("Enter real part of first complex number: ");
	        double r1 = sc.nextDouble();
	        System.out.print("Enter imaginary part of first complex number: ");
	        double i1 = sc.nextDouble();

	        // Input for second complex number
	        System.out.print("Enter real part of second complex number: ");
	        double r2 = sc.nextDouble();
	        System.out.print("Enter imaginary part of second complex number: ");
	        double i2 = sc.nextDouble();

	        // Create complex number objects
	        Complex c1 = new Complex(r1, i1);
	        Complex c2 = new Complex(r2, i2);

	        // Add the two complex numbers
	        Complex sum = c1.add(c2);

	        // Display the result
	        System.out.print("Sum of the two complex numbers: ");
	        sum.display();
	    }
	}

