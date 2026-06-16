public class Main {

    public static void main(String[] args) {

        Filter1 pin = new Filter1();
        Filter2 balance = new Filter2();
        Filter3 cash = new Filter3();

        if (pin.check()) {

            if (balance.check(2000)) {
                cash.withdraw();
            } else {
                System.out.println("Insufficient Balance");
            }

        }

    }

}