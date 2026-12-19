package com.gopoli.api.repository;

import com.gopoli.api.model.RecurringRoute;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecurringRouteRepository extends JpaRepository<RecurringRoute, Integer> {

    List<RecurringRoute> findByUserIdOrderByIdAsc(Integer userId);
}
