public class Equipment {
    private String assetTag, name, category, type, status;

    public Equipment(String assetTag, String name, String category, String type, String status) {
        this.assetTag = assetTag;
        this.name = name;
        this.category = category;
        this.type = type;
        this.status = status;
    }

    public String getAssetTag() { return assetTag; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getType() { return type; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String toFileFormat() {
        return assetTag + "," + name + "," + category + "," + type + "," + status;
    }

    @Override
    public String toString() {
        return "Asset Tag: " + assetTag + "\nName: " + name + "\nCategory: " + category
                + "\nType: " + type + "\nStatus: " + status;
    }
}