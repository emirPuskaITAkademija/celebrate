package com.academy.celebrate.application.ejb.town;

import jakarta.ejb.Local;

import java.util.List;

@Local
public interface TownServiceLocal {

    void create(Town town);

    void edit(Town town);

    void delete(Town town);

    Town find(Object id);

    List<Town> findAll();
}
