package com.techforge.structural;

import com.techforge.structural.adapter.BankTerminalAdapter;
import com.techforge.structural.adapter.LegacyBankTerminal;
import com.techforge.structural.adapter.PaymentProcessor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AdapterTest {

    @Test
    void adapterTranslatesPaymentToTerminal() {
        PaymentProcessor payment = new BankTerminalAdapter(new LegacyBankTerminal());

        assertTrue(payment.pay("Иван", 500_000));
        assertFalse(payment.pay("Иван", 500_001));
    }
}
