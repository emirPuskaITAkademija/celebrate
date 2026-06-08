package com.academy.celebrate.application.rest;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 *
 * REST service aktivacija.
 * <p>
 * Ova klasa je konfiguraciona klasa preko koje mogu definisati baznu putanju svih
 * mojih REST web servisa.
 * </p>
 */
// BASE_URL/api/hello
@ApplicationPath("/api")
public class CelebrationRestConfig extends Application {
}
