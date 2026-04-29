package fesa.alan.tareamenudominos3;

public final class ApiConfig {
    public static final String BASE_URL = "https://utilidades.vmartinez84.xyz";
    public static final String REGISTER_PATH = "/api/Pizzas/Clientes";
    public static final String LOGIN_PATH = "/api/Pizzas/Clientes/InicioDeSesiones";

    private ApiConfig() {
    }

    public static String imageUrl(String folder, String imageName) {
        return BASE_URL + "/api/" + folder + "/" + imageName;
    }

    public static String registerUrl() {
        return BASE_URL + REGISTER_PATH;
    }

    public static String loginUrl() {
        return BASE_URL + LOGIN_PATH;
    }
}