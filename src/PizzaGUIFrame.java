import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;
import java.util.List;

public class PizzaGUIFrame extends JFrame {
    JPanel mainPanel, crustPanel, toppingsPanel, sizePanel, orderPanel, buttonPanel;
    JRadioButton thinCrustRadio, regularCrustRadio, deepDishCrustRadio;
    JComboBox<String> sizeComboBox;
    JCheckBox[] toppingsCheckBox;
    JTextArea orderTextArea;
    ButtonGroup crustGroup = new ButtonGroup();

    public PizzaGUIFrame() {
        setTitle("Pizza Order Form");
        setSize(1200, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel);

        createCrustPanel();
        createToppingsPanel();
        createSizePanel();
        createOrderPanel();
        createButtonPanel();

        mainPanel.add(crustPanel, BorderLayout.NORTH);
        mainPanel.add(toppingsPanel, BorderLayout.WEST);
        mainPanel.add(sizePanel, BorderLayout.CENTER);
        mainPanel.add(orderPanel, BorderLayout.EAST);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
    }

    private void createCrustPanel()
    {
        crustPanel = new JPanel();
        crustPanel.setBorder(BorderFactory.createTitledBorder("Crust Type"));

        thinCrustRadio = new JRadioButton("Thin Crust");
        regularCrustRadio = new JRadioButton("Regular Crust");
        deepDishCrustRadio = new JRadioButton("Deep Dish Crust");

        crustGroup.add(thinCrustRadio);
        crustGroup.add(regularCrustRadio);
        crustGroup.add(deepDishCrustRadio);

        crustPanel.add(thinCrustRadio);
        crustPanel.add(regularCrustRadio);
        crustPanel.add(deepDishCrustRadio);
    }

    private void createToppingsPanel()
    {
        toppingsPanel = new JPanel();
        toppingsPanel.setBorder(BorderFactory.createTitledBorder("Toppings"));

        toppingsCheckBox = new JCheckBox[6];
        toppingsCheckBox[0] = new JCheckBox("Sausage");
        toppingsCheckBox[1] = new JCheckBox("Bacon");
        toppingsCheckBox[2] = new JCheckBox("Green Peppers");
        toppingsCheckBox[3] = new JCheckBox("Yellow Peppers");
        toppingsCheckBox[4] = new JCheckBox("Mushrooms");
        toppingsCheckBox[5] = new JCheckBox("Olives");

        for(JCheckBox checkBox : toppingsCheckBox)
        {
            toppingsPanel.add(checkBox);
        }
    }

    private void createSizePanel()
    {
        sizePanel = new JPanel();
        sizePanel.setBorder(BorderFactory.createTitledBorder("Size"));

        sizeComboBox = new JComboBox<>(new String[]{"Small", "Medium", "Large", "Super"});
        sizePanel.add(sizeComboBox);
    }

    private void createOrderPanel()
    {
        orderPanel = new JPanel();
        orderPanel.setBorder(BorderFactory.createTitledBorder("Order Details"));

        orderTextArea = new JTextArea(20, 30);
        orderTextArea.setEditable(false);
        JScrollPane orderScrollPane = new JScrollPane(orderTextArea);
        orderPanel.add(orderScrollPane);
    }

    private void createButtonPanel()
    {
        buttonPanel = new JPanel();
        JButton orderButton = new JButton("Order");
        JButton clearButton = new JButton("Clear");
        JButton quitButton = new JButton("Quit");

        orderButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(crustGroup.getSelection() != null){
                    generateOrder();
                }
                else{
                    JOptionPane.showMessageDialog(null, "Please select crust", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();

                int result = JOptionPane.showConfirmDialog(null, "Are you sure you want to quit?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (result == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });
        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);
    }

    private void generateOrder()
    {
        orderTextArea.setText("");
        //Crust Selection
        String crustSelect = "";
        if(thinCrustRadio.isSelected()){
            crustSelect = "Thin";
        }
        else if(regularCrustRadio.isSelected()){
            crustSelect = "Regular";
        }
        else if(deepDishCrustRadio.isSelected()){
            crustSelect = "Deep Dish";
        }
        //Redundant??
        else{
            JOptionPane.showMessageDialog(null, "Please select crust", "Error", JOptionPane.ERROR_MESSAGE);
        }

        //Toppings Selection
        List<String> toppingsList = new ArrayList<>();
        double toppingsPrice = 0.0;
        for (JCheckBox checkbox : toppingsCheckBox) {
            if(checkbox.isSelected()){
                toppingsList.add(checkbox.getText());
                toppingsPrice += 1.00;
            }
        }

        //Size Selection
        String sizeSelect = "";
        double sizePrice = 0.0;
        if(Objects.equals(sizeComboBox.getSelectedItem(), "Small")){
            sizeSelect = "Small";
            sizePrice = 8.00;
        }
        else if(Objects.equals(sizeComboBox.getSelectedItem(), "Medium")){
            sizeSelect = "Medium";
            sizePrice = 12.00;
        }
        else if(Objects.equals(sizeComboBox.getSelectedItem(), "Large")){
            sizeSelect = "Large";
            sizePrice = 16.00;
        }
        else{
            sizeSelect = "Super";
            sizePrice = 20.00;
        }
        double totalPrice = sizePrice + toppingsPrice;
        double tax = totalPrice * 0.07;
        double finalPrice = totalPrice + tax;

        StringBuilder receipt = new StringBuilder();
        receipt.append("=========================================\n");
        String ugly1 = String.format("$%.2f", sizePrice);
        receipt.append(crustSelect).append(", ").append(sizeSelect).append(String.format("%20s", ugly1)).append("\n");
        for(String topping : toppingsList){
            if (Objects.equals(topping, "Bacon") || Objects.equals(topping, "Olives")){
                receipt.append(topping).append("                           $1.00\n");
            }
            else if (Objects.equals(topping, "Sausage")){
                receipt.append(topping).append("                     $1.00\n");
            }
            else if (Objects.equals(topping, "Mushrooms")){
                receipt.append(topping).append("                 $1.00\n");
            }
            else{
                receipt.append(topping).append("           $1.00\n");
            }
        }
        receipt.append("Sub-total:                     $").append(String.format("%.2f", totalPrice)).append("\n");
        receipt.append("Tax:                              $").append(String.format("%.2f", tax)).append("\n");
        receipt.append("---------------------------------------------------------------------\n");
        receipt.append("Total:                           $").append(String.format("%.2f", finalPrice)).append("\n");
        receipt.append("========================================\n");

        orderTextArea.append(receipt.toString());
    }

    private void clearForm()
    {
        thinCrustRadio.setSelected(false);
        regularCrustRadio.setSelected(false);
        deepDishCrustRadio.setSelected(false);
        sizeComboBox.setSelectedIndex(0);

        for(JCheckBox checkBox : toppingsCheckBox){
            checkBox.setSelected(false);
        }
        orderTextArea.setText("");
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            PizzaGUIFrame frame = new PizzaGUIFrame();
            frame.setVisible(true);
        });
    }
}