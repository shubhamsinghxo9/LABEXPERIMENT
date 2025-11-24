class Experiment7 {

    // Method with 1 parameter
    void display(int a) {
        System.out.println("Displaying integer: " + a);
    }

    // Method with 2 parameters
    void display(int a, int b) {
        System.out.println("Displaying two integers: " + a + " and " + b);
    }

    // Method with different datatype
    void display(String msg) {
        System.out.println("Displaying message: " + msg);
    }

    public static void main(String[] args) {
        Experiment7 obj = new Experiment7();

        obj.display(10);           // calls method with one int
        obj.display(10, 20);       // calls method with two ints
        obj.display("Hello Java"); // calls method with string
    }
}
