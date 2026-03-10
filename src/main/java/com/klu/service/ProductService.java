package com.klu.service;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService 
{

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) 
    {
        this.repo = repo;
    }

    //BASIC findBy 

    public List<Product> getByCategory(String category) 
    {
        return repo.findByCategory(category);
    }

    public Product getByName(String name) 
    {
        return repo.findByName(name);
    }

    //And 

    public List<Product> getByCategoryAndPriceGreaterThan(String category, double price) 
    {
        return repo.findByCategoryAndPriceGreaterThan(category, price);
    }

    //Or

    public List<Product> getByCategoryOrName(String category, String name) 
    {
        return repo.findByCategoryOrName(category, name);
    }

    //Between 

    public List<Product> getByPriceBetween(double min, double max) {
        return repo.findByPriceBetween(min, max);
    }

    //Like

    public List<Product> getByNameLike(String keyword) 
    {
        return repo.findByNameLike("%" + keyword + "%");
    }

    //GreaterThan 

    public List<Product> getByPriceGreaterThan(double price) 
    {
        return repo.findByPriceGreaterThan(price);
    }

    //countBy 

    public long countByCategory(String category) 
    {
        return repo.countByCategory(category);
    }

    //existsBy 

    public boolean existsByName(String name) 
    {
        return repo.existsByName(name);
    }

    //deleteBy 

    public void deleteByName(String name) 
    {
        repo.deleteByName(name);
    }

    //JPQL Sorting 

    public List<Product> sortByPrice() 
    {
        return repo.sortByPrice();
    }
}