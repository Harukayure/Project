package Assignment;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ItemPanel extends JPanel {

    //referances of objects

    private StockItem item;

    private ShopGUI parentGUI;

    //GUI components to be used later on

    private JLabel imageLabel;

    private JLabel itemNameLabel;

    private JLabel stockLabel;

    private JLabel selectedQuantityLabel;

    private JButton upButton;

    private JButton downButton;

    private JButton editButton;

    //temporary user selected quantity. this QTY will later be used to add or remove stock quantity.

    private int selectedQuantity = 0;

    //constructor

    public ItemPanel(StockItem item, ShopGUI parentGUI) {

        this.item = item;

        this.parentGUI = parentGUI;

        setupPanel();

        buildGUI();

        registerHoverEvents();

        refreshDisplay();
    }

   //Setting up panels

    private void setupPanel() {

        setLayout(new BorderLayout());

        setBackground(new Color(70, 50, 30));

        setBorder(BorderFactory.createLineBorder(
                new Color(20, 15, 10),
                3
        ));

        setPreferredSize(new Dimension(220, 220));
    }

    //this part builds the GUI

    private void buildGUI() {

        JPanel topPanel = buildTopPanel();

        JPanel centerPanel = buildCenterPanel();

        JPanel bottomPanel = buildBottomPanel();

        add(topPanel, BorderLayout.NORTH);

        add(centerPanel, BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    //Top panel

    private JPanel buildTopPanel() {

        JPanel topPanel = new JPanel();

        topPanel.setBackground(new Color(90, 65, 40));

        topPanel.setLayout(new BorderLayout());

        topPanel.setBorder(
                BorderFactory.createEmptyBorder(3, 5, 3, 5)
        );

        itemNameLabel = new JLabel(item.getStockName());

        itemNameLabel.setForeground(new Color(240, 220, 180));

        itemNameLabel.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                14
        ));

        itemNameLabel.setHorizontalAlignment(SwingConstants.CENTER);

        topPanel.add(itemNameLabel, BorderLayout.CENTER);

        return topPanel;
    }

    //Center panel

    private JPanel buildCenterPanel() {

        JPanel centerPanel = new JPanel();

        centerPanel.setBackground(new Color(70, 50, 30));

        centerPanel.setLayout(new GridBagLayout());

        imageLabel = new JLabel();

        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);

        centerPanel.add(imageLabel);

        return centerPanel;
    }


    //bottom panel

    private JPanel buildBottomPanel() {

        JPanel bottomPanel = new JPanel();

        bottomPanel.setBackground(new Color(90, 65, 40));

        bottomPanel.setLayout(new GridLayout(3, 1));

        // =========================
        // STOCK LABEL
        // =========================

        stockLabel = new JLabel();

        stockLabel.setForeground(Color.WHITE);

        stockLabel.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                12
        ));

        stockLabel.setHorizontalAlignment(SwingConstants.CENTER);

        //quantity control, here is where the use selected qty is controlled by the up and down arrow

        JPanel quantityPanel = new JPanel();

        quantityPanel.setBackground(new Color(90, 65, 40));

        selectedQuantityLabel = new JLabel();

        selectedQuantityLabel.setForeground(
                new Color(255, 240, 180)
        );

        selectedQuantityLabel.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                12
        ));

        upButton = new JButton("↑");

        downButton = new JButton("↓");

        styleArrowButton(upButton);

        styleArrowButton(downButton);

        upButton.addActionListener(e -> increaseQuantity());

        downButton.addActionListener(e -> decreaseQuantity());

        quantityPanel.add(selectedQuantityLabel);

        quantityPanel.add(upButton);

        quantityPanel.add(downButton);

        //this part is the edit button that leads us to Page 2 of the program

        JPanel editPanel = new JPanel();

        editPanel.setBackground(new Color(90, 65, 40));

        editButton = new JButton("EDIT");

        editButton.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                11
        ));

        editButton.setFocusPainted(false);

        editButton.setMargin(new Insets(2, 8, 2, 8));

        editButton.setBackground(new Color(130, 90, 50));

        editButton.setForeground(Color.WHITE);

        editButton.addActionListener(e ->
                new EditItemGUI(item, parentGUI)
        );

        editPanel.add(editButton);

        //add to panel

        bottomPanel.add(stockLabel);

        bottomPanel.add(quantityPanel);

        bottomPanel.add(editPanel);

        return bottomPanel;
    }

    //hover events

    private void registerHoverEvents() {

        MouseAdapter hoverListener = new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                setBorder(BorderFactory.createLineBorder(
                        new Color(255, 220, 120),
                        4
                ));

                parentGUI.updateInfoPanel(item);
            }

            @Override
            public void mouseExited(MouseEvent e) {

                setBorder(BorderFactory.createLineBorder(
                        new Color(20, 15, 10),
                        3
                ));
            }

            @Override
            public void mouseClicked(MouseEvent e) {

                parentGUI.updateInfoPanel(item);
            }
        };

        addMouseListener(hoverListener);

        imageLabel.addMouseListener(hoverListener);

        itemNameLabel.addMouseListener(hoverListener);

        stockLabel.addMouseListener(hoverListener);

        selectedQuantityLabel.addMouseListener(hoverListener);
    }

    //increase quantity

    private void increaseQuantity() {

        if (selectedQuantity < 100) {

            selectedQuantity++;

            refreshDisplay();
        }
    }

    //decrease quantity

    private void decreaseQuantity() {

        if (selectedQuantity > 0) {

            selectedQuantity--;

            refreshDisplay();
        }
    }

    //refresh the display

    private void refreshDisplay() {

        stockLabel.setText(
                "IN STOCK: " + item.getQuantity()
        );

        selectedQuantityLabel.setText(
                "QTY: " + selectedQuantity
        );

        itemNameLabel.setText(item.getStockName());

        repaint();

        revalidate();
    }

    //reset quantity

    public void resetQuantity() {

        selectedQuantity = 0;

        refreshDisplay();
    }

    //getters

    public int getSelectedQuantity() {

        return selectedQuantity;
    }

    public StockItem getItem() {

        return item;
    }

    //local styling of the buttons

    private void styleArrowButton(JButton button) {

        button.setPreferredSize(new Dimension(32, 24));

        button.setFont(new Font(
                "Monospaced",
                Font.BOLD,
                10
        ));

        button.setMargin(new Insets(0, 0, 0, 0));

        button.setFocusPainted(false);

        button.setBackground(new Color(140, 100, 60));

        button.setForeground(Color.WHITE);
    }
}