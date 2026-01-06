package com.library.repository;

import com.library.model.CheckoutRequest;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CheckoutRequestRepository extends JpaRepository<CheckoutRequest, Long> {
    List<CheckoutRequest> findByStatus(String status);

    CheckoutRequest findFirstByStatusOrderByRequestTimeAsc(String status);
}
