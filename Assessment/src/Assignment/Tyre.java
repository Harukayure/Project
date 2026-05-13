package Assignment;
// here the Tyre is in a "IS-A" relation with StockItem
public class Tyre extends StockItem {

    //my private variables specific to this class

    private int rimSize;

    //this part is constructor chaining

    public Tyre(String name,
                String description,
                String stockCode,
                double price,
                int quantity,
                double vatRate,
                String imagePath,
                int rimSize) {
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

        this.rimSize = rimSize;
    }

    //a getter to extract data from the private variable in this class

    public int getRimSize() {
        return rimSize;
    }

    //these overrides are the main part of having a unique class which is still under StockItem. I used this to change the stock type to this specific one alongside the stock discription

    @Override
    public String getStockType() {
        return "Tyre";
    }

    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nRim Size: "
                + rimSize + " inches";
    }
}