package pn.bank.bank_client_services.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_client_services.entities.ClientEntityImpl;

import java.util.List;
import java.util.Optional;


@Transactional
@Repository
public interface BankClientRepo extends JpaRepository<ClientEntityImpl, Long> {

    @Query(
            value = " SELECT *  FROM   clients c   WHERE c.login   =  ?1   ",
            nativeQuery = true
    )
    List<ClientEntityImpl> findByLogin(String login);
}
