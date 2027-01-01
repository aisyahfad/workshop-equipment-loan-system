/* 
 * Project    : T20 - Workshop Equipment Loan System
 * File       : Equipment.java
 * Author     : Fatin Nuralya binti Abdul Rahman (1250273)
 * Structure  : Equipment Class (Object-Oriented Programming)
 */


public class Equipment {

    // Attributes to store equipment details
    private String assetTag, name, category, type, status;

    // Constructor to initialize the equipment details 
    public Equipment(String assetTag, String name, String category, String type, String status) {
        this.assetTag = assetTag;
        this.name = name;
        this.category = category;
        this.type = type;
        this.status = status;
    }
    
    //Getter methods to return equipment information - 
    public String getAssetTag() { return assetTag; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getType() { return type; }
    public String getStatus() { return status; }

    // Setter method to update the equipment status
    public void setStatus(String status) { this.status = status; }

    // Convert equipment details into comma-separated format for file storage
    public String toFileFormat() {
        return assetTag + "," + name + "," + category + "," + type + "," + status;
    }


    //Override toString() to display equipment details in a readable format
    @Override
    public String toString() {
        return "Asset Tag: " + assetTag + "\nName: " + name + "\nCategory: " + category
                + "\nType: " + type + "\nStatus: " + status;
    }
}
}
