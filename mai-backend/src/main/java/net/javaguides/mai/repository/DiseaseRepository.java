package net.javaguides.mai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import net.javaguides.mai.entity.Disease;
import java.util.Optional;

@Repository
public interface DiseaseRepository extends JpaRepository<Disease, Long> {
    @Query("SELECT d FROM Disease d WHERE d.symptoms LIKE %:symptoms%")
    Optional<Disease> findDiseaseBySymptoms(String symptoms);
}
