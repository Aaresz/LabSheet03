import javax.swing.*;
import java.util.Scanner;

public class Lab302 {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Enter your name:");
        double height = Double.parseDouble(JOptionPane.showInputDialog("Enter your height(cm.):"));
        int gender = JOptionPane.showConfirmDialog(null,
                "Are your biological gender is Male?",
                "Gender",
                JOptionPane.YES_NO_OPTION);

        if (gender == 0) {
            double ideal_weight = height - 100;
            JOptionPane.showMessageDialog(null,
                    "Hello, Mr." + name + "\nIf your height is " + height +
                            " cm.\nYour weight should be " + ideal_weight + " kg.");
        } else {
            int female_gender = JOptionPane.showConfirmDialog(null,
                    "Are your biological gender is Female?",
                    "Gender",
                    JOptionPane.YES_NO_OPTION);
            if (female_gender == 0) {
                double ideal_Fweight = height - 110;
                JOptionPane.showMessageDialog(null,
                        "Hello, Ms." + name + "\nIf your height is " + height +
                                " cm.\nYour weight should be " + ideal_Fweight + " kg.");
            } else {
                JOptionPane.showMessageDialog(null,
                        "You can use BMI to measure your weight and height.");
            }
        }
    }
}
