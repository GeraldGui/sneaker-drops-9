package com.pluralsight.sneakerdrops.service;

import com.pluralsight.sneakerdrops.data.BrandRepository;
import com.pluralsight.sneakerdrops.data.SneakerRepository;
import com.pluralsight.sneakerdrops.models.Brand;
import com.pluralsight.sneakerdrops.models.Sneaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SneakerService {

    private final SneakerRepository sneakerRepository;
    private final BrandRepository brandRepository;

    @Autowired
    public SneakerService(SneakerRepository sneakerRepository, BrandRepository brandRepository) {
        this.sneakerRepository = sneakerRepository;
        this.brandRepository = brandRepository;
    }

    public long count() {
        return sneakerRepository.count();
    }

    public List<Sneaker> allSneakers() {
        return sneakerRepository.findAll();
    }

    public List<Brand> allBrands() {
        return brandRepository.findAll();
    }

    public List<Sneaker> byYear(int year) {
        return sneakerRepository.findByReleaseYear(year);
    }

    public List<Sneaker> byModel(String model) {
        return sneakerRepository.findByModelContaining(model);
    }

    public List<Sneaker> byMaxPrice(double price) {
        return sneakerRepository.findByPriceLessThan(price);
    }
    public List<Sneaker> search(double maxPrice, int minYear) {
        return sneakerRepository.search(maxPrice, minYear);
    }
    public List<Sneaker> byBrand(String brandName) {
        return sneakerRepository.findByBrandNameContainingIgnoreCase(brandName);
    }

    public Sneaker byId(long id) {
        return sneakerRepository.findById(id).orElseThrow(() -> new NotFoundException("No sneaker with id " + id));
    }

    public Sneaker addSneaker(String model, int year, double price, long brandId) {
        Brand brand = brandRepository.findById(brandId).orElseThrow(() -> new NotFoundException("No brand with id " + brandId));
        return sneakerRepository.save(new Sneaker(model, price, year, brand));
    }

    public Sneaker updatePrice(long id, double price) {
        Sneaker sneaker = byId(id);
        sneaker.setPrice(price);
        return sneakerRepository.save(sneaker);
    }

    public void deleteSneaker(long id) {
        if (!sneakerRepository.existsById(id)) {
            throw new NotFoundException("No sneaker found by id " + id);
        }

        sneakerRepository.deleteById(id);
    }

    public void seedIfEmpty() {
        if (sneakerRepository.count() > 0) {
            return;
        }

        Brand nike = brandRepository.save(new Brand("Nike"));
        Brand jordan = brandRepository.save(new Brand("Jordan"));
        Brand adidas = brandRepository.save(new Brand("Adidas"));
        Brand newBalance = brandRepository.save(new Brand("New Balance"));
        Brand puma = brandRepository.save(new Brand("Puma"));

        sneakerRepository.save(new Sneaker("Air Force 1'07", 115.00, 1982, nike));
        sneakerRepository.save(new Sneaker("Air Jordan 13", 150.00, 1997, jordan));
        sneakerRepository.save(new Sneaker("Samba OG", 100.00, 1950, adidas));
        sneakerRepository.save(new Sneaker("574 Core", 100.00, 1988, newBalance));
        sneakerRepository.save(new Sneaker("Suede Classic", 75.00, 1968, puma));
    }
}
