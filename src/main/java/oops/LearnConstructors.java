package oops;

public class LearnConstructors {

    public static void main(String[] args) {

       Complex num1 = new Complex(2);
        Complex num2 = new Complex(4, 1);
        num1.print();
        num2.print();
        System.out.println("adding two numbers");
        //Complex result = num1.add(num2);
        Complex result = num2.add(num1);
        System.out.println(num1);
        result.print();


    }
}

class Complex{
    int a, b;

    public Complex( int a, int b){
        this.a = a;
        this.b = b;
    }

    public Complex(int real) {
        this(real, 12);
    }

    void print(){
        System.out.println(a+" + "+b+ " i");
    }

    Complex add(Complex num2 ){
        System.out.println(this);
        this.print();
        num2.print();
        return new Complex(a+num2.a, b+num2.b);
    }
}
