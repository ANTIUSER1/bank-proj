package pn.bank.bank_account_services.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_account_entity.data.Account;
import pn.bank.bank_account_services.entities.AccountImpl;

import java.util.List;

@Transactional
@Repository
public interface AccountRepo extends JpaRepository<AccountImpl, Long> {

    @Query("    SELECT  a  FROM   AccountImpl a    WHERE a.clientId  =  :cid   ")
    List<AccountImpl> findByClientId(long cid);
}
