package pn.bank.bank_account_services.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_account_services.entities.AccountEntityImpl;

import java.util.List;

@Transactional
@Repository
public interface AccountRepo extends JpaRepository<AccountEntityImpl, Long> {

    @Query("    SELECT  a  FROM   AccountEntityImpl a    WHERE a.clientId  =  :cid   ")
    List<AccountEntityImpl> findByClientId(long cid);
}
