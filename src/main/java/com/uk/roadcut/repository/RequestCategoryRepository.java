package com.uk.roadcut.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.uk.roadcut.entity.RequestCategory;

public interface RequestCategoryRepository extends JpaRepository<RequestCategory, Long> {
}
