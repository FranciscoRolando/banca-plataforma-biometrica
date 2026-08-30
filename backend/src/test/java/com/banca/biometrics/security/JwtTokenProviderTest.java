package com.banca.biometrics.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class JwtTokenProviderTest {

    private final JwtTokenProvider provider =
            new JwtTokenProvider("clave-de-firma-demo-para-la-plataforma-biometrica-2026", 3600000);

    @Test
    void generaYValidaToken() {
        String token = provider.createToken("admin");

        assertTrue(provider.validate(token));
        assertEquals("admin", provider.getUsername(token));
    }

    @Test
    void rechazaTokenInvalido() {
        assertFalse(provider.validate("token.falso.peor"));
        assertFalse(provider.validate(null));
    }
}