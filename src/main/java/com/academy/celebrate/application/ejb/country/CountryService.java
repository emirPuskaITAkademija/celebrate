package com.academy.celebrate.application.ejb.country;

import com.academy.celebrate.application.ejb.AbstractDao;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

//EJB Enterprise Java Bean
@Stateless
public class CountryService extends AbstractDao<Country> implements CountryServiceLocal {


    // "Razdvoji kreiranje objekat od njihovog korištenja"
    // Ja ne želim da kreiram entityManager. To ćeš ti uraditi prema persistence.xml
    @PersistenceContext(unitName = "celebrationPU")
    private EntityManager entityManager;

    public CountryService() {
        super(Country.class);
    }

    @Override
    protected EntityManager entityManager() {
        return entityManager;
    }
}
