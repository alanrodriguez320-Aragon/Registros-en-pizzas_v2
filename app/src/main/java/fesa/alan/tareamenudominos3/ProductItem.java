package fesa.alan.tareamenudominos3;

public class ProductItem {
    private final String name;
    private final String description;
    private final String category;
    private final String imageName;
    private final int localImageResId;

    public ProductItem(String name, String description, String category, String imageName, int localImageResId) {
        this.name = name;
        this.description = description;
        this.category = category;
        this.imageName = imageName;
        this.localImageResId = localImageResId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getImageName() { return imageName; }
    public int getLocalImageResId() { return localImageResId; }

    public String getRemoteUrl() {
        return ApiConfig.imageUrl(category.toLowerCase(), imageName);
    }
}
