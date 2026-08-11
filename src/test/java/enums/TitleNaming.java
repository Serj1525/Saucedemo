package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum TitleNaming {
    //region Ошибки отображения страницы
    PRODUCTS("Products"),
    CART("Your Cart"),
    CHECKOUT("Checkout: Your Information");
    //endregion

    @Getter
    private final String displayName;
}
