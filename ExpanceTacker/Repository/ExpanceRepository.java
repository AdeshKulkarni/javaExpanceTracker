package com.ExpanceTacker.ExpanceTacker.Repository;


import com.ExpanceTacker.ExpanceTacker.DTO.ExpanceDTO;
import com.ExpanceTacker.ExpanceTacker.Entity.ExpanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ExpanceRepository extends JpaRepository<ExpanceEntity, Long> {


}
