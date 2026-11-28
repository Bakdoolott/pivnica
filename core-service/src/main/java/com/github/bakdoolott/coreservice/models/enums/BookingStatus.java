package com.github.bakdoolott.coreservice.models.enums;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public enum BookingStatus {
    PENDING,
    AWAITING_CONFIRMATION,
    CONFIRMED,
    SEATED,
    REJECTED,
    CANCELLED,
    EXPIRED,
    NO_SHOW,
    COMPLETED;

    private static final Set<BookingStatus> BLOCKING =
            Collections.unmodifiableSet(EnumSet.of(
                    PENDING,
                    AWAITING_CONFIRMATION,
                    CONFIRMED,
                    SEATED
            ));

    private static final Set<BookingStatus> CANCELLABLE_BY_ADMIN =
            Collections.unmodifiableSet(EnumSet.of(
                    PENDING,
                    AWAITING_CONFIRMATION,
                    CONFIRMED,
                    SEATED
            ));

    public static Set<BookingStatus> blocking() {
        return BLOCKING;
    }

    public static Set<BookingStatus> cancellableByAdmin() {
        return CANCELLABLE_BY_ADMIN;
    }
}
