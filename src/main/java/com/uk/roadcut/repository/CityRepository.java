package com.uk.roadcut.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uk.roadcut.entity.City;

public interface CityRepository extends JpaRepository<City, Long> {
}
