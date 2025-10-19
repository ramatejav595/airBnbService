package com.airBnbservice.airBnbApp.PricingStrategy;

import com.airBnbservice.airBnbApp.entity.Inventory;
import java.math.BigDecimal;

public interface PricingStrategy {

    BigDecimal calculatePrice(Inventory inventory);
}
