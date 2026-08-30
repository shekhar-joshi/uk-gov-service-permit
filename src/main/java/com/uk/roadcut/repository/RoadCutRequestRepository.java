package com.uk.roadcut.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uk.roadcut.entity.RoadCutRequest;

public interface RoadCutRequestRepository extends JpaRepository<RoadCutRequest, Long> {
}