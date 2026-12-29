public class equipment {

    private String assetTag;
    private String name;
    private String category;
    private String type;
    private String status;

    public equipment(String assetTag, String name,
                     String category, String type, String status) {
        this.assetTag = assetTag;
        this.name = name;
        this.category = category;
        this.type = type;
        this.status = status;
    }

    public String getAssetTag() {
        return assetTag;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getType() {
        return type;
    }

    public String getStatus() {
        return status;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Asset Tag: " + assetTag +
               "\nName: " + name +
               "\nCategory: " + category +
               "\nType: " + type +
               "\nStatus: " + status;
    }

    public String toFileFormat() {
        return assetTag + "," + name + "," +
               category + "," + type + "," + status;
    }
}
