import javax.swing.*;
public class FirstSwing {
public static void main(String[] args) {
JFrame frame = new JFrame("My First Swing App"); // Window
frame.setSize(400, 300); // Width, Height
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close app on X
JLabel label = new JLabel("Hello, Swing!"); // Text label
frame.add(label); // Add label to window
frame.setVisible(true); // Show the window
}
}