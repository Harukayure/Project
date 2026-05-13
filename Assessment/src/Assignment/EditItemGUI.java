package Assignment;

import javax.swing.*;
import java.awt.*;
//this is my page 2, of the project where an item after being selected can be edited to change some of its attributes but not all.
public class EditItemGUI extends JFrame {

    //referances of objects to be used later

    private StockItem item;

    private ShopGUI parentGUI;

    //GUI components

    private JLabel imageLabel;

    private JTextArea previewArea;

    private JTextField nameField;
    private JTextField descriptionField;
    private JTextField stockCodeField;
    private JTextField priceField;
    private JTextField vatField;

    private JButton saveButton;
    private JButton cancelButton;

    //constructor

    public EditItemGUI(StockItem item, ShopGUI parentGUI) {

        this.item = item;
        this.parentGUI = parentGUI;

        setupWindow();

        buildGUI();

        loadItemData();

        setVisible(true);
    }

    //baseline window setup

    private void setupWindow() {

        setTitle("EDIT ITEM");

        setSize(1200, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(30, 25, 20));
    }

    //now we build the GUI

    private void buildGUI() {

        //main panel

        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        mainPanel.setBackground(new Color(30, 25, 20));

        //left panel

        JPanel leftPanel = buildLeftPanel();

        //right panel

        JPanel rightPanel = buildRightPanel();

        mainPanel.add(leftPanel);

        mainPanel.add(rightPanel);

        add(mainPanel, BorderLayout.CENTER);

        //panel for the bottom 2 buttons

        JPanel buttonPanel = buildButtonPanel();

        add(buttonPanel, BorderLayout.SOUTH);
    }

    //left panel

    private JPanel buildLeftPanel() {

        JPanel leftPanel = new JPanel();

        leftPanel.setLayout(new BorderLayout());

        leftPanel.setBackground(new Color(55, 40, 25));

        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        //image

        imageLabel = new JLabel();

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        try {

            ImageIcon icon = new ImageIcon(item.getImagePath());

            Image scaled = icon.getImage().getScaledInstance(
                    250,
                    250,
                    Image.SCALE_SMOOTH
            );

            imageLabel.setIcon(new ImageIcon(scaled));

        } catch (Exception e) {

            imageLabel.setText("NO IMAGE");
        }

        leftPanel.add(imageLabel, BorderLayout.NORTH);

        //preview area of the "current data" before editing

        previewArea = new JTextArea();

        previewArea.setEditable(false);

        previewArea.setFont(new Font("Monospaced", Font.BOLD, 20));

        previewArea.setBackground(new Color(240, 220, 180));

        previewArea.setForeground(Color.BLACK);

        previewArea.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(previewArea);

        leftPanel.add(scrollPane, BorderLayout.CENTER);

        return leftPanel;
    }

    //on the right panel it is all the attributes, but some are editable and some are not

    private JPanel buildRightPanel() {

        JPanel rightPanel = new JPanel();

        rightPanel.setLayout(new GridLayout(10, 1, 10, 10));

        rightPanel.setBackground(new Color(40, 30, 20));

        rightPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        Font labelFont = new Font("Monospaced", Font.BOLD, 22);

        Font fieldFont = new Font("Monospaced", Font.PLAIN, 20);

        //name

        JLabel nameLabel = createLabel("NAME:", labelFont);

        nameField = createField(fieldFont);

        //description

        JLabel descriptionLabel = createLabel("DESCRIPTION:", labelFont);

        descriptionField = createField(fieldFont);

        //stock code is not editable

        JLabel stockCodeLabel = createLabel("STOCK CODE:", labelFont);

        stockCodeField = createField(fieldFont);

        stockCodeField.setEditable(false);

        //price

        JLabel priceLabel = createLabel("PRICE W/O VAT:", labelFont);

        priceField = createField(fieldFont);

        //VAT

        JLabel vatLabel = createLabel("VAT RATE:", labelFont);

        vatField = createField(fieldFont);

        // adding the components

        rightPanel.add(nameLabel);
        rightPanel.add(nameField);

        rightPanel.add(descriptionLabel);
        rightPanel.add(descriptionField);

        rightPanel.add(stockCodeLabel);
        rightPanel.add(stockCodeField);

        rightPanel.add(priceLabel);
        rightPanel.add(priceField);

        rightPanel.add(vatLabel);
        rightPanel.add(vatField);

        return rightPanel;
    }

    //Bottom panel is made of 2 buttons Save and Cancel, with action listeners

    private JPanel buildButtonPanel() {

        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(new Color(25, 20, 15));

        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        saveButton = new JButton("SAVE");

        cancelButton = new JButton("CANCEL");

        styleButton(saveButton, new Color(70, 120, 50));

        styleButton(cancelButton, new Color(140, 50, 40));

        //when button is clicked

        saveButton.addActionListener(e -> saveChanges());

        cancelButton.addActionListener(e -> dispose());

        buttonPanel.add(cancelButton);

        buttonPanel.add(Box.createHorizontalStrut(20));

        buttonPanel.add(saveButton);

        return buttonPanel;
    }

    //using this to load the item data and refreshing the Text in the text field

    private void loadItemData() {

        nameField.setText(item.getName());

        descriptionField.setText(item.getDescription());

        stockCodeField.setText(item.getStockCode());

        priceField.setText(String.valueOf(item.getPrice()));

        vatField.setText(String.valueOf(item.getVatRate()));

        refreshPreview();
    }

    //saving the changes

    private void saveChanges() {

        try {

            //reads GUI values

            String newName = nameField.getText();

            String newDescription = descriptionField.getText();

            double newPrice = Double.parseDouble(priceField.getText());

            double newVat = Double.parseDouble(vatField.getText());

            //this step is validation to make sure no unwanted values are able to be saved

            if (newName.isBlank()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Name cannot be empty."
                );

                return;
            }

            if (newDescription.isBlank()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Description cannot be empty."
                );

                return;
            }

            if (newPrice < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Price cannot be negative."
                );

                return;
            }

            if (newVat < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "VAT cannot be negative."
                );

                return;
            }

            //objects are updated

            item.setName(newName);

            item.setDescription(newDescription);

            item.setPrice(newPrice);

            item.setVatRate(newVat);

            //the page is refreshed

            refreshPreview();

            if (parentGUI != null) {

                parentGUI.refreshDisplay();
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Item updated successfully!"
            );

            dispose();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid number entered."
            );
        }
    }

    //refresh preview

    private void refreshPreview() {

        previewArea.setText(item.toString());
    }

    //these are helper methods

    private JLabel createLabel(String text, Font font) {

        JLabel label = new JLabel(text);

        label.setFont(font);

        label.setForeground(new Color(240, 220, 180));

        return label;
    }

    private JTextField createField(Font font) {

        JTextField field = new JTextField();

        field.setFont(font);

        field.setBackground(new Color(70, 55, 40));

        field.setForeground(new Color(240, 220, 180));

        field.setCaretColor(Color.WHITE);

        field.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        return field;
    }

    private void styleButton(JButton button, Color color) {

        button.setFont(new Font("Monospaced", Font.BOLD, 24));

        button.setFocusPainted(false);

        button.setBackground(color);

        button.setForeground(Color.WHITE);

        button.setPreferredSize(new Dimension(220, 70));
    }
}