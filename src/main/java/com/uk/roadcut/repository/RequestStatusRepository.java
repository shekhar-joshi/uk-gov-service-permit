package com.uk.roadcut.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.uk.roadcut.entity.RequestStatus;

public interface RequestStatusRepository extends JpaRepository<RequestStatus, Long> {
}
