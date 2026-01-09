package eComAppV2.model;

import java.time.LocalDateTime;

/**
 * Represents a user request for an unavailable product
 */
public class ProductRequest {

    private final String productType;
    private final double expectedPrice;
    private final LocalDateTime requestTime;

    public ProductRequest(String productType, double expectedPrice) {
        this.productType = productType;
        this.expectedPrice = expectedPrice;
        this.requestTime = LocalDateTime.now();
    }

    public String getProductType() {
        return productType;
    }

    public double getExpectedPrice() {
        return expectedPrice;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return "Requested Product: " + productType +
               ", Expected Price: ₹" + expectedPrice +
               ", Requested At: " + requestTime;
    }
}
