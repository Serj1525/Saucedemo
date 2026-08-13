package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum ErrorMessage {
    PAGE_TITLE_ERROR("Name of the page doesn't correspond to the expected"),
    FIRST_NAME_ERROR("Error: First Name is required"),
    LAST_NAME_ERROR("Error: Last Name is required"),
    POSTAL_CODE_ERROR("Error: Postal Code is required");

    @Getter
    private final String displayError;
}
