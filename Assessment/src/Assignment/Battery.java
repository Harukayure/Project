package Assignment;
// here the Battery is in a "IS-A" relation with StockItem
public class Battery extends StockItem {

    //my private variables specific to this class

    private int warrantyMonths;

    //this part is constructor chaining

    public Battery(String name,
                   String description,
                   String stockCode,
                   double price,
                   int quantity,
                   double vatRate,
                   String imagePath,
                   int warrantyMonths) {
        // must load StockItem.java first using super as without it NavSys does not exist
        super(
                name,
                description,
                stockCode,
                price,
                quantity,
                vatRate,
                imagePath
        );

        this.warrantyMonths = warrantyMonths;
    }

    //a getter to extract data from the private variable in this class

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    //these overrides are the main part of having a unique class which is still under StockItem. I used this to change the stock type to this specific one alongside the stock discription

    @Override
    public String getStockType() {
        return "Battery";
    }

    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nWarranty: "
                + warrantyMonths + " months";
    }
}