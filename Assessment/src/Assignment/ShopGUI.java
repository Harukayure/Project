package Assignment;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ShopGUI extends JFrame {

    // using polymorphism logic all 4 sub-classes are under the parent class StockItem and can be used as such

    private ArrayList<StockItem> items;

    private ArrayList<ItemPanel> itemPanels;

    //GUI

    private JTextArea infoArea;

    private JLabel mechanicLabel;

    private JPanel inventoryPanel;

    private JButton buyButton;

    private JButton sellButton;

    //constructor to construct the main GUI layout

    public ShopGUI() {

        items = new ArrayList<>();

        itemPanels = new ArrayList<>();

        createSampleItems();

        setupWindow();

        buildGUI();

        setVisible(true);
    }

    //the baseline layout of the JFrame UI

    private void setupWindow() {

        setTitle("SHOP INVENTORY SYSTEM");

        setSize(1250, 800);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(30, 25, 20));
    }

    //now we build the GUI by dividing it up into 2 sides

    private void buildGUI() {

        //left side
        JPanel leftPanel = buildLeftPanel();

        //right side
        JPanel rightPanel = buildRightPanel();

        add(leftPanel, BorderLayout.WEST);

        add(rightPanel, BorderLayout.CENTER);
    }

    //Left panel

    private JPanel buildLeftPanel() {

        //Here, to make it so that the Text could appear "on-top" of the background image, i made a sub-class to handle it. Here, we just define the location, dimentions and the borders

        ImagePanel leftPanel = new ImagePanel(
                "assets/backgrounds/infoBackground.png"
        );

        leftPanel.setPreferredSize(new Dimension(450, 900));

        leftPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );


        //the main information area where all the data about the products and any updates will be displayed.

        infoArea = new JTextArea();

        infoArea.setEditable(false);

        infoArea.setLineWrap(true);

        infoArea.setWrapStyleWord(true);

        infoArea.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                20
        ));

        //default text, text colour, font etc.

        infoArea.setOpaque(false);

        infoArea.setForeground(Color.BLACK);

        infoArea.setMargin(new Insets(20, 20, 20, 20));

        infoArea.setText(
                "HOVER OVER AN ITEM\n\n" +
                        "Information will appear here."
        );

        JScrollPane scrollPane = new JScrollPane(infoArea);

        // Made scrollpane transparent too
        scrollPane.setOpaque(false);

        scrollPane.getViewport().setOpaque(false);

        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        leftPanel.add(scrollPane, BorderLayout.CENTER);

        return leftPanel;
    }

    //Now, the right panel is where the Items are "stored" it is divided up into 4 x 3 for the items and also, a Buy and Sell button.

    private JPanel buildRightPanel() {

        JPanel rightPanel = new JPanel();

        rightPanel.setLayout(new BorderLayout());

        rightPanel.setBackground(new Color(30, 25, 20));

        //this is the main grid layout for the items

        inventoryPanel = new JPanel();

        inventoryPanel.setBackground(new Color(30, 25, 20));

        inventoryPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        inventoryPanel.setLayout(new GridLayout(4, 3, 20, 20));

        generateItemPanels();

        rightPanel.add(inventoryPanel, BorderLayout.CENTER);

        //the Buy and Sell buttons

        JPanel bottomPanel = buildBottomPanel();

        rightPanel.add(bottomPanel, BorderLayout.SOUTH);

        return rightPanel;
    }

    //bottom panel, to set the size, colour and action listeners for the Buy and Sell buttons

    private JPanel buildBottomPanel() {

        JPanel bottomPanel = new JPanel();

        bottomPanel.setBackground(new Color(20, 15, 10));

        bottomPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        buyButton = new JButton("BUY");

        sellButton = new JButton("SELL");

        styleButton(buyButton, new Color(70, 120, 60));

        styleButton(sellButton, new Color(150, 60, 50));

        //button events

        buyButton.addActionListener(e -> buyItems());

        sellButton.addActionListener(e -> sellItems());

        bottomPanel.add(buyButton);

        bottomPanel.add(Box.createHorizontalStrut(30));

        bottomPanel.add(sellButton);

        return bottomPanel;
    }

    // now we full the right panel with all the items by calling on them with item.add

    private void createSampleItems() {

        // Tyres

        items.add(new Tyre(
                "Sport Tyre",
                "High grip performance tyre.",
                "TY101",
                89.99,
                25,
                0.175,
                "assets/items/tyre1.png", //couldn't find a way to fit the images properly so basically scrapped the idea.
                18
        ));

        items.add(new Tyre(
                "Offroad Tyre",
                "Heavy-duty offroad tyre.",
                "TY102",
                120.50,
                14,
                0.175,
                "assets/items/tyre2.png",
                20
        ));

        items.add(new Tyre(
                "Eco Tyre",
                "Fuel efficient road tyre.",
                "TY103",
                74.99,
                40,
                0.175,
                "assets/items/tyre3.png",
                17
        ));

        //batteries

        items.add(new Battery(
                "12V Battery",
                "Standard vehicle battery.",
                "BT201",
                145.00,
                12,
                0.175,
                "assets/items/battery1.png",
                24
        ));

        items.add(new Battery(
                "Heavy Duty Battery",
                "Long life truck battery.",
                "BT202",
                210.00,
                8,
                0.175,
                "assets/items/battery2.png",
                36
        ));

        items.add(new Battery(
                "Compact Battery",
                "Small lightweight battery.",
                "BT203",
                95.99,
                20,
                0.175,
                "assets/items/battery3.png",
                18
        ));

        //NavSys

        items.add(new NavSys(
                "RoadMaster GPS",
                "Touchscreen GPS navigation.",
                "NV301",
                350.00,
                6,
                0.175,
                "assets/items/nav1.png",
                "2026.1"
        ));

        items.add(new NavSys(
                "City Navigator",
                "Urban route navigation system.",
                "NV302",
                299.99,
                10,
                0.175,
                "assets/items/nav2.png",
                "2025.4"
        ));

        items.add(new NavSys(
                "Explorer GPS",
                "Advanced offroad GPS system.",
                "NV303",
                420.00,
                4,
                0.175,
                "assets/items/nav3.png",
                "2026.3"
        ));

        //Bumpers

        items.add(new Bumper(
                "Standard Bumper",
                "Basic protection against minor impacts.",
                "BU401",
                99.99,
                6,
                0.175,
                "assets/items/nav1.png",
                "Normal"
        ));

        items.add(new Bumper(
                "Step Bumper",
                "Commonly used on trucks and SUVs",
                "BU402",
                499.99,
                10,
                0.175,
                "assets/items/nav2.png",
                "Very good"
        ));

        items.add(new Bumper(
                "Tube Bumper",
                "Maximum durability against obstacles",
                "BU403",
                999.99,
                4,
                0.175,
                "assets/items/nav3.png",
                "Best of all"
        ));
    }



    //this is to generate item panels

    private void generateItemPanels() {

        inventoryPanel.removeAll();

        itemPanels.clear();

        for (StockItem item : items) {

            ItemPanel panel = new ItemPanel(item, this);

            itemPanels.add(panel);

            inventoryPanel.add(panel);
        }

        inventoryPanel.revalidate();

        inventoryPanel.repaint();
    }

    //after any changes we must update info displayer section

    public void updateInfoPanel(StockItem item) {

        infoArea.setText(item.toString());
    }

    //buying items (here we call the addStock method in StockItem

    private void buyItems() {

        boolean boughtAnything = false;

        for (ItemPanel panel : itemPanels) {

            int quantity = panel.getSelectedQuantity();

            if (quantity > 0) {

                boolean success =
                        panel.getItem().addStock(quantity);

                if (success) {

                    boughtAnything = true;

                    JOptionPane.showMessageDialog(
                            this,
                            "Bought " +
                                    quantity +
                                    " " +
                                    panel.getItem().getName()
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Total quantity cannot be more than 100 for " +
                                    panel.getItem().getName()
                    );
                }

                panel.resetQuantity();
            }
        }

        if (!boughtAnything) {

            JOptionPane.showMessageDialog(
                    this,
                    "No items selected."
            );
        }

        refreshDisplay();
    }

    //selling items (here we call the sellStock method in StockItem

    private void sellItems() {

        boolean soldAnything = false;

        for (ItemPanel panel : itemPanels) {

            int quantity = panel.getSelectedQuantity();

            if (quantity > 0) {

                boolean success =
                        panel.getItem().sellStock(quantity);

                if (success) {

                    soldAnything = true;

                    JOptionPane.showMessageDialog(
                            this,
                            "Sold " +
                                    quantity +
                                    " " +
                                    panel.getItem().getName()
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Not enough stock for " +
                                    panel.getItem().getName()
                    );
                }

                panel.resetQuantity();
            }
        }

        if (!soldAnything) {

            JOptionPane.showMessageDialog(
                    this,
                    "No items sold."
            );
        }

        refreshDisplay();
    }

    //refreshing the displays after buy or sell stock

    public void refreshDisplay() {

        repaint();

        revalidate();

        infoArea.repaint();

        inventoryPanel.repaint();
    }

    //local styling for buttons

    private void styleButton(JButton button, Color color) {

        button.setPreferredSize(new Dimension(220, 70));

        button.setFocusPainted(false);

        button.setFont(new Font("Monospaced", Font.BOLD, 26));

        button.setBackground(color);

        button.setForeground(Color.WHITE);
    }
}