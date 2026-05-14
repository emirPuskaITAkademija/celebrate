package com.academy.celebrate.application.ejb.privilege;

import com.academy.celebrate.application.ejb.AbstractDao;
import com.academy.celebrate.application.ejb.town.Town;
import com.academy.celebrate.application.ejb.town.TownServiceLocal;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class PrivilegeService extends AbstractDao<Privilege> implements PrivilegeServiceLocal {
    @PersistenceContext(unitName = "celebrationPU")
    private EntityManager entityManager;

    public PrivilegeService() {
        super(Privilege.class);
    }

    @Override
    protected EntityManager entityManager() {
        return entityManager;
    }
}
