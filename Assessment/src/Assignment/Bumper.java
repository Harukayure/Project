package Assignment;
// here the Bumper is in a "IS-A" relation with StockItem
public class Bumper extends StockItem {

    //my private variables specific to this class

    private String Quality;

    //this part is constructor chaining

    public Bumper(String name,
                  String description,
                  String stockCode,
                  double price,
                  int quantity,
                  double vatRate,
                  String imagePath,
                  String Quality) {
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

        this.Quality = Quality;
    }

    //a getter to extract data from the private variable in this class

    public String getRimSize() {
        return Quality;
    }

    //these overrides are the main part of having a unique class which is still under StockItem. I used this to change the stock type to this specific one alongside the stock discription

    @Override
    public String getStockType() {
        return "Bumper";
    }

    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nQuality: " + Quality;
    }
}