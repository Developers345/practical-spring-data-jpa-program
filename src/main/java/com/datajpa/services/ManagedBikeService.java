package com.datajpa.services;

import com.datajpa.entities.Bike;
import com.datajpa.repositories.BikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ManagedBikeService {

    @Autowired
    private BikeRepository bikeRepository;

    @Transactional
    public List<Bike> getBikes()
    {
        final List<Bike> bikes = new ArrayList<>();
         bikeRepository.findAll().forEach(b->{
            bikes.add(b);
        });
        return bikes;
    }
}
