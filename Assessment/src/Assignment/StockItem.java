package Assignment;

public class StockItem {

    //These are my private variables for the backbone of all objects

    private String name;
    private String description;
    private String stockCode;

    private double price;
    private int quantity;

    private double vatRate;

    // Path to image asset, was never used at the end :(
    private String imagePath;

    //The Constructor method, made so that later on when an object needs to be made, simply this method can be called.

    public StockItem(String name,
                     String description,
                     String stockCode,
                     double price,
                     int quantity,
                     double vatRate,
                     String imagePath) {

        this.name = name;
        this.description = description;
        this.stockCode = stockCode;

        this.price = price;
        this.quantity = quantity;

        this.vatRate = vatRate;

        this.imagePath = imagePath;
    }

   //List of all my Getter Methods. These are here to made the private data "available" to the rest of the classes, so that outside classes can "use" the data without ever having touched the orginal private data.

    public String getName() {
        return name;
    }

    // These can be and will be Overridden by sub-classes
    public String getStockName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getStockDescription() {
        return description;
    }

    public String getStockCode() {
        return stockCode;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getVatRate() {
        return vatRate;
    }

    public String getImagePath() {
        return imagePath;
    }

    //This makes the default type to be "Unknown", can be and will be overridden to be used to display StockItem Types by Sub-classes

    public String getStockType() {

        return "Unknown";
    }

    //List of all my setters

    public void setName(String name) {

        // Validation to protect from unwanted names
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setDescription(String description) {

        // Validation to protect from unwanted descriptions
        if (description != null && !description.isBlank()) {
            this.description = description;
        }
    }

    public void setPrice(double price) {

        // Validation to not let the programme set less than 0 price
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setVatRate(double vatRate) {

        // Validation to make sure the vatRate is not negative
        if (vatRate >= 0) {
            this.vatRate = vatRate;
        }
    }



    //My VAT calculation methods

    // Returns VAT amount only
    public double calculateVAT() {

        return price * vatRate;
    }

    // Returns full price including VAT
    public double getPriceWithVAT() {

        return price + calculateVAT();
    }

    // these Stock methods are the cental "method" to be later used for any quantity manipulation

    // Add stock to inventory
    public boolean addStock(int amount) {

        if (amount <= 0) {
            return false;
        }

        // Max stock limit the total number of QTY must stay bellow 100
        if (quantity + amount > 100) {
            return false;
        }
        //adds user selected amount to the quantity
        quantity += amount;

        return true;
    }

    // Sell stock from inventory
    public boolean sellStock(int amount) {

        if (amount <= 0) {
            return false;
        }

        // what happens when the stock is less then requested to sell
        if (amount > quantity) {
            return false;
        }
        //otherwise
        quantity -= amount;

        return true;
    }


    // Returns formatted VAT %
    public String getVatPercentage() {

        return String.format("%.1f%%", vatRate * 100);
    }

    // Returns formatted price
    public String getFormattedPrice() {

        return String.format("%.2f", price);
    }

    // Returns formatted VAT value
    public String getFormattedVAT() {

        return String.format("%.2f", calculateVAT());
    }

    // Returns formatted price with VAT
    public String getFormattedPriceWithVAT() {

        return String.format("%.2f", getPriceWithVAT());
    }

    // There is the Main Display method, the Already formatted Strings, used together with Strings and symbols to output needed Strings.

    @Override
    public String toString() {

        return
                "Stock Type: " + getStockType() +
                        "\nName: " + getStockName() +
                        "\nDescription: " + getStockDescription() +
                        "\nStock Code: " + stockCode +
                        "\nPrice without VAT: £" + getFormattedPrice() +
                        "\nVAT: £" + getFormattedVAT() + " (" + getVatPercentage() + ")" +
                        "\nPrice with VAT: £" + getFormattedPriceWithVAT() +
                        "\nTotal in Stock: " + quantity;
    }
}