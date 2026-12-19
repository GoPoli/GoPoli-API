package com.gopoli.api.repository;

import com.gopoli.api.model.Location;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Integer> {}
