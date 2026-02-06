package Syllabus;





abstract class Payment {


    abstract void pay(double amount);
}


class CreditCardPayment extends Payment {

    @Override
    void pay(double amount) {

        System.out.println("Amount Paid: " + amount);
    }
}


class UPIPayment extends Payment {

    @Override
    void pay(double amount) {

        System.out.println("Amount Paid: " + amount);
    }
}


class Main {

    public static void main(String[] args) {


        Payment payment = new CreditCardPayment(); ;


        payment.pay(700.45);

        System.out.println();

        payment = new UPIPayment();
        payment.pay(200);
    }
}