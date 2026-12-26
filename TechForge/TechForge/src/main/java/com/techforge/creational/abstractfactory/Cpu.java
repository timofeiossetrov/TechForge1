package com.techforge.creational.abstractfactory;

import com.techforge.creational.prototype.Prototype;

public interface Cpu extends Component, Prototype<Cpu> {

    int cores();
}
