package exam.rising.tide.metro_accounts_ms.repository;

import exam.rising.tide.metro_accounts_ms.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Customer, Long> {
}
