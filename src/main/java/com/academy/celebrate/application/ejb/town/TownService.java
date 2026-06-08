package com.academy.celebrate.application.ejb.town;

import com.academy.celebrate.application.ejb.AbstractDao;
import com.academy.celebrate.application.ejb.country.Country;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class TownService extends AbstractDao<Town> implements TownServiceLocal {
    @PersistenceContext(unitName = "celebrationPU")
    private EntityManager entityManager;

    public TownService() {
        super(Town.class);
    }

    @Override
    protected EntityManager entityManager() {
        return entityManager;
    }

    @Override
    public void create(Town town) {
        Integer countryId = town.getCountry().getId();
        Country country = entityManager.find(Country.class, countryId);
        if(country == null){
            throw new IllegalArgumentException("Country not found: %s".formatted(countryId));
        }
        town.setCountry(country);
        super.create(town);
    }
}
