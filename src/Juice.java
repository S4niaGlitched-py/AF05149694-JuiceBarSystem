public class Juice {

    int    id;
    String juiceName;
    String ingredients;
    String size;
    double price;
    String category;
    String availability;

    // Constructor
    Juice(int id, String juiceName, String ingredients, String size,
          double price, String category, String availability) {
        this.id           = id;
        this.juiceName    = juiceName;
        this.ingredients  = ingredients;
        this.size         = size;
        this.price        = price;
        this.category     = category;
        this.availability = availability;
    }
}