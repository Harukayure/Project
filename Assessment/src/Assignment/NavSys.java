package Assignment;
// here the NavSys is in a "IS-A" relation with StockItem
public class NavSys extends StockItem {

    //my private variables specific to this class

    private String mapVersion;

    //this part is constructor chaining

    public NavSys(String name,
                  String description,
                  String stockCode,
                  double price,
                  int quantity,
                  double vatRate,
                  String imagePath,
                  String mapVersion) {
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

        this.mapVersion = mapVersion;
    }

    //a getter to extract data from the private variable in this class

    public String getMapVersion() {
        return mapVersion;
    }

    //these overrides are the main part of having a unique class which is still under StockItem. I used this to change the stock type to this specific one alongside the stock discription

    @Override
    public String getStockType() {
        return "NavSys";
    }

    @Override
    public String getStockDescription() {

        return getDescription()
                + "\nMap Version: "
                + mapVersion;
    }
}