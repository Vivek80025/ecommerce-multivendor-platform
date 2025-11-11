package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {

}
