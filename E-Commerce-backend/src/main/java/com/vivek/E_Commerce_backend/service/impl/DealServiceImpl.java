package com.vivek.E_Commerce_backend.service.impl;

import com.vivek.E_Commerce_backend.modal.Deal;
import com.vivek.E_Commerce_backend.modal.HomeCategory;
import com.vivek.E_Commerce_backend.repository.DealRepository;
import com.vivek.E_Commerce_backend.repository.HomeCategoryRepository;
import com.vivek.E_Commerce_backend.service.DealService;
import com.vivek.E_Commerce_backend.service.HomeCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ExpressionException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DealServiceImpl implements DealService {
    @Autowired
    private DealRepository dealRepository;

    @Autowired
    private HomeCategoryRepository homeCategoryRepository;
    @Override
    public Deal createDeal(Deal deal) {
        HomeCategory category = homeCategoryRepository
                .findById(deal.getCategory().getId()).orElse(null);
        Deal newDeal = new Deal();
        newDeal.setCategory(category);
        newDeal.setDiscount(deal.getDiscount());
        return dealRepository.save(newDeal);
    }

    @Override
    public List<Deal> getDeals() {
        return dealRepository.findAll();
    }

    @Override
    public Deal updateDeal(Deal deal, Long id) throws Exception {

        Deal existingDeal = dealRepository.findById(id).orElse(null);
        HomeCategory category=homeCategoryRepository.findById(deal.getCategory().getId()).orElse(null);

        if(existingDeal!=null){
            if(deal.getDiscount()!=null){
                existingDeal.setDiscount(deal.getDiscount());
            }
            if(category!=null){
                existingDeal.setCategory(category);
            }
            return dealRepository.save(existingDeal);
        }
        throw new Exception("Deal not found");

    }

    @Override
    public void deleteDeal(Long id) throws Exception {
        Deal deal = dealRepository.findById(id).orElseThrow(()->
                new Exception("deal not found"));

        dealRepository.delete(deal);
    }
}
