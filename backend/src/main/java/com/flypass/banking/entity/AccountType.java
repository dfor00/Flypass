package com.flypass.banking.entity;

public enum AccountType {
    SAVINGS,
    CHECKING;

    public String getPrefix() {
        return switch (this) {
            case SAVINGS -> "53";
            case CHECKING -> "33";
        };
    }
}
