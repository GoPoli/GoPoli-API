package com.gopoli.api.repository;

import com.gopoli.api.model.Trip;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Integer> {

    List<Trip> findByCreatorIdAndStatusId(Integer creatorId, Integer statusId);

    List<Trip> findByStatusId(Integer statusId);

    List<Trip> findByIdInAndStatusId(Collection<Integer> ids, Integer statusId);
}
