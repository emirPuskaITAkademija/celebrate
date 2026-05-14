package com.academy.celebrate.application.rest;

import com.academy.celebrate.application.ejb.town.TownServiceLocal;
import jakarta.inject.Inject;

public class RegistrationRestService {
    @Inject
    private TownServiceLocal townServiceLocal;
}
