package com.academy.celebrate.application.ejb.town;

import com.academy.celebrate.application.ejb.AbstractDao;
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
}
