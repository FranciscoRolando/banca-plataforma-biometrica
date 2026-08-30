package com.banca.biometrics.service;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Usuarios de demostración. En producción las credenciales se resuelven
 * contra el directorio corporativo o el IAM del banco.
 */
@Service
public class DemoUserService {

    private final Map<String, String> users = new ConcurrentHashMap<>();

    public DemoUserService() {
        users.put("admin", "admin123");
        users.put("consulta", "consulta123");
    }

    public boolean matches(String username, String password) {
        if (username == null || password == null) {
            return false;
        }
        return password.equals(users.get(username));
    }
}