package pn.bank.bank_client_services.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import pn.bank.bank_client_services.entities.ClientEntityImpl;


@Transactional
@Repository
public interface BankClientRepo extends JpaRepository<ClientEntityImpl, Long> {
}
