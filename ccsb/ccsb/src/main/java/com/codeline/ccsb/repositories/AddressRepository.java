package com.codeline.ccsb.repositories;

import com.codeline.ccsb.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AddressRepository extends JpaRepository<Address, Integer> {

    @Query("SELECT a FROM Address a WHERE a.id = :id AND a.isActive = true")
    Address getAddressById(Integer id);

    @Query("SELECT a FROM Address a WHERE a.id IN (:id) AND a.isActive = true")
    List<Address> getAddressesByIds(List<Integer> id);

    @Query("SELECT a FROM Address a WHERE a.city = :city AND a.isActive = true")
    List<Address> getActiveAddressesByCity(String city);
}
