package com.datajpa.repositories;

import com.datajpa.entities.Bike;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BikeRepository extends CrudRepository<Bike,Integer> {
    @Override
     <S extends Bike> S save(S entity);
    @Override
     Optional<Bike> findById(Integer integer);
    @Override
     Iterable<Bike> findAll();
    @Override
     long count();
    @Override
     void delete(Bike entity);
    @Override
    void deleteById(Integer integer);
}
