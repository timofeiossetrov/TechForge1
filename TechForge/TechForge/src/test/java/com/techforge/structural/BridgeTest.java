package com.techforge.structural;

import com.techforge.TestData;
import com.techforge.order.Order;
import com.techforge.structural.bridge.HtmlRenderer;
import com.techforge.structural.bridge.PlainTextRenderer;
import com.techforge.structural.bridge.Receipt;
import com.techforge.structural.composite.SingleItem;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BridgeTest {

    @Test
    void sameDocumentUsesDifferentRenderers() {
        Order order = new Order(1, TestData.gamingComputer());
        SingleItem item = new SingleItem("Товар", 100);

        String text = new Receipt(new PlainTextRenderer(), order, item).print();
        String html = new Receipt(new HtmlRenderer(), order, item).print();

        assertTrue(text.startsWith("-----"));
        assertTrue(html.startsWith("<html>"));
    }
}
