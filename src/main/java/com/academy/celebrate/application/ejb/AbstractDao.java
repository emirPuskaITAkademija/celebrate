package com.academy.celebrate.application.ejb;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaQuery;

import java.io.Serializable;
import java.util.List;

public abstract class AbstractDao<E extends Serializable> {

    private final Class<E> entityClass;

    public AbstractDao(Class<E> entityClass) {
        this.entityClass = entityClass;
    }

    protected abstract EntityManager entityManager();

    public void create(E entity) {
        entityManager().persist(entity);
    }

    public void edit(E entity) {
        entityManager().merge(entity);
    }

    public void delete(E entity) {
        EntityManager em = entityManager();
        em.remove(em.merge(entity));
    }

    public E find(Object id) {
        return entityManager().find(entityClass, id);
    }

    public List<E> findAll() {
        CriteriaQuery<E> criteriaQuery = entityManager().getCriteriaBuilder().createQuery(entityClass);
        criteriaQuery.select(criteriaQuery.from(entityClass));
        return entityManager().createQuery(criteriaQuery).getResultList();
    }
}
