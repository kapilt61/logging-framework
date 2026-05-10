package logging;

import com.google.gson.Gson;
import logging.config.ConfigManager;
import logging.external.PaymentService;

import java.math.BigDecimal;

public class LoggerApplication {

    public static void main(String[] args) {
        ConfigManager.initConfig(new Gson());
        PaymentService paymentService = new PaymentService();
        paymentService.initPayment(BigDecimal.TEN);
    }
}
