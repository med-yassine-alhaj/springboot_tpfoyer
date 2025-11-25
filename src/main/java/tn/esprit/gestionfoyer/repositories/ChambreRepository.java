package tn.esprit.gestionfoyer.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.esprit.gestionfoyer.entities.Chambre;

import java.util.List;

@Repository
public interface ChambreRepository extends JpaRepository<Chambre, Long> {
    List<Chambre> findByTypeChambre(String type);
    Chambre findByNumeroChambre(long numeroChambre);
    @Query("select e from Chambre e join e.reservations reservation where reservation.idReservation=:idReservation")
    List<Chambre> findByReservation(@Param("idReservation") String idReservation);

}
