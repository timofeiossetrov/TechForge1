package com.techforge.structural.proxy;

import com.techforge.order.Order;
import java.util.List;

public interface Warehouse {

    List<StockUnit> reserve(Order order);
}
