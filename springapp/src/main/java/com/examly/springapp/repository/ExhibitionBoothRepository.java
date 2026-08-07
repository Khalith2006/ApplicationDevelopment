package com.examly.springapp.repository;

import com.examly.springapp.model.ExhibitionBooth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExhibitionBoothRepository extends JpaRepository<ExhibitionBooth, Long> {
}
