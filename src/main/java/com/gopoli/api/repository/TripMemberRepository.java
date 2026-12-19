package com.gopoli.api.repository;

import com.gopoli.api.model.TripMember;
import com.gopoli.api.model.TripMemberId;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface TripMemberRepository extends JpaRepository<TripMember, TripMemberId> {

    List<TripMember> findByTripId(Integer tripId);

    List<TripMember> findByTripIdIn(Collection<Integer> tripIds);

    List<TripMember> findByUserId(Integer userId);

    long countByTripId(Integer tripId);
}
