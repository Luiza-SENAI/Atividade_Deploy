package com.professores1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.professores1.Entity.ProfessorEntity;

public interface ProfessorRepository extends JpaRepository<ProfessorEntity, Long> {

}
