package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Deal;

import java.util.List;

public interface DealService {
    Deal createDeal(Deal deal);
    List<Deal> getDeals();
    Deal updateDeal(Deal deal,Long id) throws Exception;
    void deleteDeal(Long id) throws Exception;
}
