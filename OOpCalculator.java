class operations {
    public double number1;
    public double number2;
    public double result;

    public operations(double number1, double number2) {
        this.number1 = number1;
        this.number2 = number2;
    }
    
    public double operation() {
        return result;
    }

    public void display() {
        System.out.println(result);
    }
}

class Add extends operations {

    Add(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    public double operation() {
        result = number1 + number2;
        return result;
    }
}

class Subtract extends operations {

    Subtract(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    public double operation() {
        result = number1 - number2;
        return result;
    }
}

class Multiply extends operations {

    Multiply(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    public double operation() {
        result = number1 * number2;
        return result;
    }
}

class Divide extends operations {

    Divide(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    public double operation() {
        result = number1 / number2;
        return result;
    }
}

class OOpCalculator {
    public static void main(String [] args) {
        Add a = new Add(6,7);
        Subtract b = new Subtract(6,7);
        Multiply c = new Multiply(6,7);
        Divide d = new Divide(6,7);

        a.operation();
        a.display();
        b.operation();
        b.display();
        c.operation();
        c.display();
        d.operation();
        d.display();
    }
}
