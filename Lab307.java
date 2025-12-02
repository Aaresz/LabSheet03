import javax.swing.*;

public class Lab307 {
    public static void main(String[] args) {
        double price,sum=0;
        while (true) {
            price = Double.parseDouble(JOptionPane.showInputDialog("Input price [press 0 to stop]:"));
            while (price < 0) {
                price = Double.parseDouble(JOptionPane.showInputDialog("Invalid score!!\nInput price [press 0 to stop]:"));
            }
            sum = sum + price;
            if (price == 0) {
                JOptionPane.showMessageDialog(null,
                        "Total price is " + sum + " baht.");
            }
        }

    }
}
