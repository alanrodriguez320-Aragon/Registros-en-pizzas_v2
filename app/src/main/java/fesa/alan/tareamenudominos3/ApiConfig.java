package fesa.alan.tareamenudominos3;

public final class ApiConfig {
    public static final String BASE_URL = "https://utilidades.vmartinez84.xyz";
    public static final String MENUS_PATH = "/api/Pizzas/Menus";
    public static final String PIZZAS_PATH = "/api/Pizzas/Pizzas";
    public static final String POLLOS_PATH = "/api/Pizzas/Pollos";
    public static final String ADICIONALES_PATH = "/api/Pizzas/Adicionales";
    public static final String BEBIDAS_PATH = "/api/Pizzas/Bebidas";
    public static final String TAMANIOS_PATH = "/api/Pizzas/Pizzas/Tamanios";
    public static final String MASAS_PATH = "/api/Pizzas/Pizzas/Masas";
    public static final String REGISTER_PATH = "/api/Pizzas/Clientes";
    public static final String LOGIN_PATH = "/api/Pizzas/Clientes/InicioDeSesiones";
    public static final String ORDENES_PATH = "/api/Pizzas/Clientes/Ordenes";

    private ApiConfig() {
    }

    public static String imageUrl(String folder, String imageName) {
        return BASE_URL + "/api/" + folder + "/" + imageName;
    }

    public static String resourceUrl(String path) {
        if (path == null || path.trim().isEmpty()) {
            return "";
        }
        String cleanPath = path.trim();
        if (cleanPath.startsWith("http://") || cleanPath.startsWith("https://")) {
            return cleanPath;
        }
        if (!cleanPath.startsWith("/")) {
            cleanPath = "/" + cleanPath;
        }
        return BASE_URL + cleanPath;
    }

    public static String menusUrl() {
        return BASE_URL + MENUS_PATH;
    }

    public static String productsUrl(String category) {
        if (ProductData.CATEGORY_POLLO.equals(category)) {
            return BASE_URL + POLLOS_PATH;
        }
        if (ProductData.CATEGORY_ADICIONALES.equals(category)) {
            return BASE_URL + ADICIONALES_PATH;
        }
        if (ProductData.CATEGORY_BEBIDAS.equals(category)) {
            return BASE_URL + BEBIDAS_PATH;
        }
        return BASE_URL + PIZZAS_PATH;
    }

    public static String registerUrl() {
        return BASE_URL + REGISTER_PATH;
    }

    public static String loginUrl() {
        return BASE_URL + LOGIN_PATH;
    }

    public static String orderUrl() {
        return BASE_URL + ORDENES_PATH;
    }
}