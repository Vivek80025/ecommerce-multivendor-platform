package com.vivek.E_Commerce_backend.domain;

public enum AccountStatus {

    PENDING_VERIFICATION,  // Account is created but not yet verified by Admin
    ACTIVE,                // Account is active and in good standing
    SUSPENDED,             // Accound is temporarily suspended, possible due to violation
    DEACTIVATED,           // Account is deactivated, user may have chosen to deactivate it
    BANNED,                // Account is permanently banned due to severe violations
    CLOSED                 // Account is permanently closed, possible at user request
}
