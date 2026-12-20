package com.workintech.s18d1.dao;

import com.workintech.s18d1.entity.BreadType;
import com.workintech.s18d1.entity.Burger;

import java.util.List;

public interface BurgerDao {

    public Burger save(Burger burger);

    public Burger findById(Long id);

    public List<Burger> findAll();

    public List<Burger> findByPrice(double price);

    public List<Burger> findByBreadType(BreadType breadType);

    public List<Burger> findByContent(String content);

    public Burger update(Burger burger);

    public Burger remove(Long id);

}
