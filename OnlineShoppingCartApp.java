import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.util.ArrayList;

// Product class
class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

// Shopping cart item class
class CartItem {
    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity(int amount) {
        quantity += amount;
    }

    public double getSubtotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return product.getName() + "  x " + quantity
                + "  -  Rs. " + String.format("%.2f", getSubtotal());
    }
}

// Shopping Cart class
class ShoppingCart {
    private ArrayList<CartItem> items = new ArrayList<>();

    public void addProduct(Product product, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getName().equals(product.getName())) {
                item.increaseQuantity(quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
        }
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;

        for (CartItem item : items) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void clearCart() {
        items.clear();
    }
}

// Main GUI Application
public class OnlineShoppingCartApp extends JFrame {

    private ShoppingCart cart = new ShoppingCart();

    private DefaultListModel<CartItem> cartModel =
            new DefaultListModel<>();

    private JList<CartItem> cartList = new JList<>(cartModel);

    private JLabel totalLabel = new JLabel("Total: Rs. 0.00");

    private JComboBox<Integer> quantityBox =
            new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});

    private Product[] products = {
        new Product("Headphones", 999),
        new Product("Keyboard", 699),
        new Product("Mouse", 399),
        new Product("Smart Watch", 1499),
        new Product("USB Cable", 199),
        new Product("Speaker", 799)
    };

    public OnlineShoppingCartApp() {
        setTitle("Online Shopping Cart");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(new BorderLayout(15, 15));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 41, 59));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("ONLINE SHOPPING");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel subtitle = new JLabel("Shop your favorite products");
        subtitle.setForeground(new Color(210, 220, 235));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel heading = new JPanel(new GridLayout(2, 1, 0, 5));
        heading.setOpaque(false);
        heading.add(title);
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);

        // Main panel
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 15, 0));
        mainPanel.setOpaque(false);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        // Product panel
        JPanel productPanel = new JPanel(new BorderLayout(10, 10));
        productPanel.setBackground(Color.WHITE);
        productPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel productTitle = new JLabel("Available Products");
        productTitle.setFont(new Font("Arial", Font.BOLD, 20));

        productPanel.add(productTitle, BorderLayout.NORTH);

        JPanel productGrid = new JPanel(new GridLayout(0, 2, 12, 12));
        productGrid.setBackground(Color.WHITE);

        for (Product product : products) {
            productGrid.add(createProductCard(product));
        }

        JScrollPane productScroll = new JScrollPane(productGrid);
        productScroll.setBorder(null);
        productScroll.getViewport().setBackground(Color.WHITE);

        productPanel.add(productScroll, BorderLayout.CENTER);

        // Cart panel
        JPanel cartPanel = new JPanel(new BorderLayout(10, 10));
        cartPanel.setBackground(Color.WHITE);
        cartPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        JLabel cartTitle = new JLabel("My Shopping Cart");
        cartTitle.setFont(new Font("Arial", Font.BOLD, 20));

        cartPanel.add(cartTitle, BorderLayout.NORTH);

        cartList.setFont(new Font("Arial", Font.PLAIN, 14));
        cartList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cartList.setFixedCellHeight(38);

        JScrollPane cartScroll = new JScrollPane(cartList);
        cartScroll.setBorder(new LineBorder(new Color(230, 230, 230)));

        cartPanel.add(cartScroll, BorderLayout.CENTER);

        // Cart bottom section
        JPanel bottomPanel = new JPanel(new GridLayout(4, 1, 0, 10));
        bottomPanel.setBackground(Color.WHITE);

        JLabel quantityLabel = new JLabel("Quantity for next product:");
        quantityLabel.setFont(new Font("Arial", Font.PLAIN, 13));

        JPanel quantityPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        quantityPanel.setBackground(Color.WHITE);
        quantityPanel.add(quantityLabel);
        quantityPanel.add(quantityBox);

        totalLabel.setFont(new Font("Arial", Font.BOLD, 20));
        totalLabel.setForeground(new Color(20, 140, 90));

        JButton removeButton = new JButton("Remove Selected Item");
        removeButton.setBackground(new Color(220, 70, 70));
        removeButton.setForeground(Color.WHITE);
        removeButton.setFocusPainted(false);

        JButton checkoutButton = new JButton("CHECKOUT");
        checkoutButton.setBackground(new Color(30, 120, 220));
        checkoutButton.setForeground(Color.WHITE);
        checkoutButton.setFont(new Font("Arial", Font.BOLD, 16));
        checkoutButton.setFocusPainted(false);

        removeButton.addActionListener(e -> removeSelectedItem());

        checkoutButton.addActionListener(e -> checkout());

        bottomPanel.add(quantityPanel);
        bottomPanel.add(totalLabel);
        bottomPanel.add(removeButton);
        bottomPanel.add(checkoutButton);

        cartPanel.add(bottomPanel, BorderLayout.SOUTH);

        mainPanel.add(productPanel);
        mainPanel.add(cartPanel);

        add(mainPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    // Creates a product card
    private JPanel createProductCard(Product product) {

        JPanel card = new JPanel(new GridLayout(4, 1, 0, 5));
        card.setBackground(new Color(248, 250, 252));
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 225, 232)),
                BorderFactory.createEmptyBorder(12, 12, 12, 12)));

        JLabel icon = new JLabel(getProductIcon(product.getName()));
        icon.setHorizontalAlignment(SwingConstants.CENTER);
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));

        JLabel name = new JLabel(product.getName());
        name.setHorizontalAlignment(SwingConstants.CENTER);
        name.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel price = new JLabel("Rs. " + product.getPrice());
        price.setHorizontalAlignment(SwingConstants.CENTER);
        price.setForeground(new Color(20, 140, 90));
        price.setFont(new Font("Arial", Font.BOLD, 15));

        JButton addButton = new JButton("Add to Cart");
        addButton.setBackground(new Color(30, 120, 220));
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);

        addButton.addActionListener(e -> {
            int quantity = (Integer) quantityBox.getSelectedItem();
            cart.addProduct(product, quantity);
            refreshCart();
        });

        card.add(icon);
        card.add(name);
        card.add(price);
        card.add(addButton);

        return card;
    }

    // Simple product icons
    private String getProductIcon(String name) {
        switch (name) {
            case "Headphones": return "🎧";
            case "Keyboard": return "⌨";
            case "Mouse": return "🖱";
            case "Smart Watch": return "⌚";
            case "USB Cable": return "🔌";
            case "Speaker": return "🔊";
            default: return "🛍";
        }
    }

    // Updates cart and total
    private void refreshCart() {
        cartModel.clear();

        for (CartItem item : cart.getItems()) {
            cartModel.addElement(item);
        }

        totalLabel.setText(
                "Total: Rs. " + String.format("%.2f", cart.getTotal()));
    }

    // Removes selected item
    private void removeSelectedItem() {
        int selectedIndex = cartList.getSelectedIndex();

        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select an item to remove.");
            return;
        }

        cart.removeItem(selectedIndex);
        refreshCart();
    }

    // Checkout
    private void checkout() {
        if (cart.getItems().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Your cart is empty!",
                    "Shopping Cart",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        double total = cart.getTotal();

        int choice = JOptionPane.showConfirmDialog(this,
                "Your total bill is Rs. "
                + String.format("%.2f", total)
                + "\nDo you want to place your order?",
                "Confirm Order",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            JOptionPane.showMessageDialog(this,
                    "Order placed successfully!\n"
                    + "Total Amount: Rs. "
                    + String.format("%.2f", total),
                    "Order Successful",
                    JOptionPane.INFORMATION_MESSAGE);

            cart.clearCart();
            refreshCart();
        }
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new OnlineShoppingCartApp();
        });
    }
}