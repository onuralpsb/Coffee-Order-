import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

enum Drink {
    ESPRESSO("Espresso", 60),
    AMERICANO("Americano", 70),
    LATTE("Latte", 90),
    CAPPUCCINO("Cappuccino", 85),
    TURKISH_COFFEE("Turkish Coffee", 55);

    String name;
    int price;

    Drink(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return name;
    }
}

class CoffeeOrderFrame extends JFrame {

    JComboBox<Drink> drinks;
    JRadioButton small, medium, large;
    JCheckBox extra;
    JLabel priceLabel;
    JSpinner quantitySpinner;

    int price;

    CoffeeOrderFrame() {
        setTitle("Coffee Order");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // NORTH
        JPanel top = new JPanel();
        drinks = new JComboBox<>(Drink.values());
        top.add(new JLabel("Drink:"));
        top.add(drinks);
        add(top, BorderLayout.NORTH);

        // CENTER
        JPanel center = new JPanel(new GridLayout(1, 2));

        JPanel sizePanel = new JPanel();
        sizePanel.setBorder(BorderFactory.createTitledBorder("Size"));

        small = new JRadioButton("Small");
        medium = new JRadioButton("Medium");
        large = new JRadioButton("Large");

        ButtonGroup group = new ButtonGroup();
        group.add(small);
        group.add(medium);
        group.add(large);

        small.setSelected(true);

        sizePanel.add(small);
        sizePanel.add(medium);
        sizePanel.add(large);

        JPanel extraPanel = new JPanel();
        extraPanel.setBorder(BorderFactory.createTitledBorder("Extras"));

        extra = new JCheckBox("Extra shot");
        extraPanel.add(extra);

        center.add(sizePanel);
        center.add(extraPanel);
        add(center, BorderLayout.CENTER);

        // SOUTH
        JPanel bottom = new JPanel();
        priceLabel = new JLabel();
        JButton order = new JButton("Order");

        // BONUS: quantity spinner (1-10)
        quantitySpinner = new JSpinner(
            new SpinnerNumberModel(1, 1, 10, 1)
        );

        bottom.add(new JLabel("Quantity:"));
        bottom.add(quantitySpinner);
        bottom.add(priceLabel);
        bottom.add(order);
        add(bottom, BorderLayout.SOUTH);

        // One shared ActionListener for drink, size and extra controls
        ActionListener listener = e -> updatePrice();

        drinks.addActionListener(listener);
        small.addActionListener(listener);
        medium.addActionListener(listener);
        large.addActionListener(listener);
        extra.addActionListener(listener);

        // BONUS: update total when quantity changes
        quantitySpinner.addChangeListener(e -> updatePrice());

        // ORDER BUTTON
        order.addActionListener(e -> {
            String size = "Small";

            if (medium.isSelected()) {
                size = "Medium";
            }

            if (large.isSelected()) {
                size = "Large";
            }

            String shot = extra.isSelected() ? " with extra shot" : "";
            int quantity = (int) quantitySpinner.getValue();

            JOptionPane.showMessageDialog(
                this,
                "You ordered: " + quantity + " x " +
                size + " " + drinks.getSelectedItem() +
                shot + " - " + price + " ₺"
            );
        });

        updatePrice();
        setVisible(true);
    }

    void updatePrice() {
        Drink d = (Drink) drinks.getSelectedItem();
        price = d.price;

        if (medium.isSelected()) {
            price += 15;
        }

        if (large.isSelected()) {
            price += 25;
        }

        if (extra.isSelected()) {
            price += 20;
        }

        // BONUS: multiply the unit price by the selected quantity
        price *= (int) quantitySpinner.getValue();

        priceLabel.setText("Price: " + price + " ₺");
    }
}

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CoffeeOrderFrame::new);
    }
}
