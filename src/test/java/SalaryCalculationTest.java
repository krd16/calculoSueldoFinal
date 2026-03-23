import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SalaryCalculationTest {
    SalaryCalculation salaryCalculation = new SalaryCalculation();

    @BeforeEach
    void resetClass() {
        salaryCalculation = new SalaryCalculation();
    }

    @Test
    void testSalaryPlus300() {
        assertEquals(1700, salaryCalculation.calculateSalary(1400, 3001));
        assertEquals(1700, salaryCalculation.calculateSalary(1400, 3634));
    }

    @Test
    void testSalaryPlus200() {
        assertEquals(1700, salaryCalculation.calculateSalary(1500, 3001));
        assertEquals(1700, salaryCalculation.calculateSalary(1500, 3164));
    }

    @Test
    void testSalaryPlus100() {
        assertEquals(1300, salaryCalculation.calculateSalary(1200, 1000));
        assertEquals(1300, salaryCalculation.calculateSalary(1200, 2999));
        assertEquals(1600, salaryCalculation.calculateSalary(1500, 1643));
    }

    @Test
    void testSalaryNoAddition() {
        assertEquals(1600, salaryCalculation.calculateSalary(1600, 785));
        assertEquals(1600, salaryCalculation.calculateSalary(1600, 1));
        assertEquals(1600, salaryCalculation.calculateSalary(1600, 999));
    }
}