package com.ahmedezzat.accountingquiz.logic

/** Pure calculation logic, kept separate from the UI so it can be unit-tested. */
object Calculators {
    /** Food cost % = food cost / food sales * 100. Returns null on invalid input. */
    fun foodCostPercent(foodCost: Double, foodSales: Double): Double? =
        if (foodSales > 0 && foodCost >= 0) foodCost / foodSales * 100 else null

    /** Prime cost % = (food cost + labor cost) / sales * 100. */
    fun primeCostPercent(foodCost: Double, laborCost: Double, sales: Double): Double? =
        if (sales > 0 && foodCost >= 0 && laborCost >= 0) (foodCost + laborCost) / sales * 100 else null

    /** Break-even sales = fixed costs / contribution margin ratio. */
    fun breakEvenSales(fixedCosts: Double, variableCostPercent: Double): Double? {
        val margin = 1 - variableCostPercent / 100
        return if (fixedCosts >= 0 && margin > 0) fixedCosts / margin else null
    }

    /** Score: 10 points per correct answer plus a streak bonus capped at +10. */
    fun pointsFor(streakBeforeAnswer: Int): Int = 10 + minOf(streakBeforeAnswer, 5) * 2
}
