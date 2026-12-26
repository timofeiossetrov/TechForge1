package com.techforge.creational.abstractfactory;

import com.techforge.creational.prototype.Prototype;

public interface Ram extends Component, Prototype<Ram> {

    int sizeGb();
}
