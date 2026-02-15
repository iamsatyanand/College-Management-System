package com.satyanand.collegems.repository;

import com.satyanand.collegems.entity.AdmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdmissionRepository extends JpaRepository<AdmissionRecord, Long> {
}
