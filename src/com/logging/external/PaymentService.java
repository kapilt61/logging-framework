package logging.external;

import logging.Logger;
import logging.manager.LogManager;

import java.math.BigDecimal;

public class PaymentService {

    private final Logger logger = LogManager.getLogManager().getLogger(PaymentService.class);

    public void initPayment(BigDecimal amount) {

        logger.info("Payment service initializing... " + amount);
        logger.error("Payment service initializing... " + amount);
        logger.debug("Payment service initializing... " + amount);
    }
}
