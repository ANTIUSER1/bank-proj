package pn.bank.bank_account_services.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_account_services.entities.Account;

import java.util.List;

@Transactional
@Repository
public interface AccountRepo extends JpaRepository<Account, Long> {

   @Query("    SELECT  a  FROM   Account a    WHERE a.clientId  =  :cid   ")
   List<Account> findByClientId(long cid );
}
