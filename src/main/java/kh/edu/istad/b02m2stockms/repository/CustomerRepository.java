package kh.edu.istad.b02m2stockms.repository;

import kh.edu.istad.b02m2stockms.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
