package com.ahmedezzat.accountingquiz

import com.ahmedezzat.accountingquiz.logic.Calculators
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CalculatorsTest {
    @Test fun foodCost() = assertEquals(30.0, Calculators.foodCostPercent(30000.0, 100000.0)!!, 0.001)
    @Test fun primeCost() = assertEquals(58.0, Calculators.primeCostPercent(30000.0, 28000.0, 100000.0)!!, 0.001)
    @Test fun breakEven() = assertEquals(200000.0, Calculators.breakEvenSales(60000.0, 70.0)!!, 0.001)
    @Test fun invalidInputs() {
        assertNull(Calculators.foodCostPercent(10.0, 0.0))
        assertNull(Calculators.breakEvenSales(60000.0, 100.0))
    }
    @Test fun streakPoints() {
        assertEquals(10, Calculators.pointsFor(0))
        assertEquals(20, Calculators.pointsFor(9))
    }
}
