import java.util.Scanner;

// VIEW → User interaction
public class ATMView {
    Scanner sc = new Scanner(System.in);

    public int getAmount() {
        System.out.print("Enter amount to withdraw: ");
        return sc.nextInt();
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}