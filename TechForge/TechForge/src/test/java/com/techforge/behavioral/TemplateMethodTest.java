package com.techforge.behavioral;

import com.techforge.TestData;
import com.techforge.behavioral.template.GamingAssembly;
import com.techforge.behavioral.template.OfficeAssembly;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TemplateMethodTest {

    @Test
    void gamingAssemblyAddsStressTest() {
        List<String> steps = new GamingAssembly().run(TestData.gamingComputer());

        assertEquals(5, steps.size());
        assertTrue(steps.contains("Стресс-тест под нагрузкой"));
    }

    @Test
    void officeAssemblySkipsStressTest() {
        List<String> steps = new OfficeAssembly().run(TestData.gamingComputer());

        assertEquals(4, steps.size());
    }
}
