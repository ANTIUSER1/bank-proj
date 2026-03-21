package pn.bank.bank_account_services.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_account_services.entities.Account;

@Transactional
@Repository
public interface BankAccountRepo extends JpaRepository<Account, Long> {
}
