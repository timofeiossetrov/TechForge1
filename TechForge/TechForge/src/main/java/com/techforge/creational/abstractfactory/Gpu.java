package com.techforge.creational.abstractfactory;

import com.techforge.creational.prototype.Prototype;

public interface Gpu extends Component, Prototype<Gpu> {

    int memoryGb();
}
