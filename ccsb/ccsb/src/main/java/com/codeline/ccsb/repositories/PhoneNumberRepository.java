package com.codeline.ccsb.repositories;

import com.codeline.ccsb.entities.PhoneNumber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PhoneNumberRepository extends JpaRepository<PhoneNumber, Integer> {

    @Query("SELECT p FROM PhoneNumber p WHERE p.id = :id AND p.isActive = true")
    PhoneNumber getPhoneNumberById(Integer id);

    @Query("SELECT p FROM PhoneNumber p WHERE p.id IN (:id) AND p.isActive = true")
    List<PhoneNumber> getPhoneNumbersByIds(List<Integer> id);

    @Query("SELECT p FROM PhoneNumber p WHERE p.countryCode = :countryCode AND p.isActive = true")
    List<PhoneNumber> getActivePhoneNumbersByCountryCode(String countryCode);
}
