package fesa.alan.tareamenudominos3;

public class ProductItem {
    private final int id;
    private final String name;
    private final String description;
    private final String category;
    private final String imageName;
    private final String imagePath;
    private final String ingredients;
    private final double price;
    private final int localImageResId;

    public ProductItem(String name, String description, String category, String imageName, int localImageResId) {
        this(0, name, description, category, imageName, "", "", 0, localImageResId);
    }

    public ProductItem(int id, String name, String description, String category, String imagePath, String ingredients, double price, int localImageResId) {
        this(id, name, description, category, "", imagePath, ingredients, price, localImageResId);
    }

    private ProductItem(int id, String name, String description, String category, String imageName, String imagePath, String ingredients, double price, int localImageResId) {
        this.id = id;
        this.name = valueOrDefault(name, "Sin nombre");
        this.description = valueOrDefault(description, "Sin descripcion");
        this.category = valueOrDefault(category, "");
        this.imageName = valueOrDefault(imageName, "");
        this.imagePath = valueOrDefault(imagePath, "");
        this.ingredients = valueOrDefault(ingredients, "");
        this.price = price;
        this.localImageResId = localImageResId;
    }

    private static String valueOrDefault(String value, String fallback) {
        return value == null || value.trim().isEmpty() || "null".equals(value) ? fallback : value;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getImageName() { return imageName; }
    public String getImagePath() { return imagePath; }
    public String getIngredients() { return ingredients; }
    public double getPrice() { return price; }
    public int getLocalImageResId() { return localImageResId; }

    public String getRemoteUrl() {
        if (!imagePath.isEmpty()) {
            return ApiConfig.resourceUrl(imagePath);
        }
        return ApiConfig.imageUrl(category.toLowerCase(), imageName);
    }
}