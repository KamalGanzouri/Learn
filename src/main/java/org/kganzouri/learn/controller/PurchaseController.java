package org.kganzouri.learn.controller;

import org.kganzouri.learn.entity.Purchase;
import org.kganzouri.learn.repo.PurchaseRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
public class PurchaseController {
    private final PurchaseRepository purchaseRepository;

    public PurchaseController(PurchaseRepository purchaseRepository) {
        this.purchaseRepository = purchaseRepository;
    }

    @PostMapping
    public void postPurchase(@RequestBody Purchase purchase){
        purchaseRepository.storePurchase(purchase);
    }

    @GetMapping
    protected List<Purchase> getPurchases(){
        return purchaseRepository.findAllPurchases();
    }
}
