package lk.ijse.cloudnonrelationaldatabasesimplementation.repository;

import lk.ijse.cloudnonrelationaldatabasesimplementation.entity.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * ========================================================
 * Author  : Shamodha Sahan
 * GitHub  : https://github.com/shamodhas
 * Website : https://shamodha.com
 * ========================================================
 * Date    : 12/5/2026 1:37 AM
 * Project : cloud-non-relational-databases-implementation
 * ========================================================
 */

public interface CustomerRepository extends MongoRepository<Customer, String> {
}
