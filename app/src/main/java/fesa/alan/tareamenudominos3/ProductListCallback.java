package fesa.alan.tareamenudominos3;

import java.util.List;

public interface ProductListCallback {
    void onSuccess(List<ProductItem> products);
    void onError(String message);
}