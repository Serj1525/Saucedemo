package enums;

public enum ErrorMessage {
    //region Ошибки отображения страницы
    PAGE_TITLE_ERROR("Name of the page doesn't correspond to the expected"),
    //endregion

    //region Ошибки заполнения данных заказа
    FIRST_NAME_ERROR("Error: First Name is required"),
    LAST_NAME_ERROR("Error: Last Name is required"),
    POSTAL_CODE_ERROR("Error: Postal Code is required");
    //endregion

    private final String displayError;

    ErrorMessage(String displayError) {
        this.displayError = displayError;
    }

    public String getDisplayError() {
        return displayError;
    }
}
