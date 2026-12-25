package com.ahmedezzat.accountingquiz.data

data class TermQuestion(val arabicPrompt: String, val choices: List<String>, val correctIndex: Int, val explanationAr: String)

data class JournalScenario(
    val storyAr: String,
    val debitChoices: List<String>,
    val correctDebitIndex: Int,
    val creditChoices: List<String>,
    val correctCreditIndex: Int,
    val explanationAr: String
)

/** All content is educational sample data. No real company data. */
object QuizData {
    val termQuestions = listOf(
        TermQuestion("إيه المصطلح الإنجليزي لـ«قائمة الأرباح والخسائر»؟", listOf("Balance Sheet", "Profit & Loss Statement", "Cash Flow Statement", "Trial Balance"), 1, "P&L بتعرض الإيرادات والمصروفات وصافي الربح عن فترة."),
        TermQuestion("«مطابقة الإيرادات» بالإنجليزي؟", listOf("Revenue Reconciliation", "Inventory Count", "Payroll Processing", "Budgeting"), 0, "مقارنة المبيعات بالتحصيلات الفعلية وتفسير أي فرق."),
        TermQuestion("«التكلفة الأساسية» في المطاعم؟", listOf("Fixed Cost", "Prime Cost", "Sunk Cost", "Overhead"), 1, "Prime Cost = تكلفة الأكل + تكلفة العمالة."),
        TermQuestion("«أعمار ديون العملاء»؟", listOf("Accounts Payable", "AR Aging", "Bank Reconciliation", "Accruals"), 1, "AR Aging بيصنف أرصدة العملاء حسب مدة الاستحقاق."),
        TermQuestion("«التسوية البنكية»؟", listOf("Bank Reconciliation", "Cash Flow", "Treasury", "Journal Entry"), 0, "مطابقة رصيد الدفاتر مع كشف البنك وتفسير البنود المعلقة."),
        TermQuestion("«نقطة التعادل»؟", listOf("Break-even Point", "Gross Margin", "Net Profit", "Working Capital"), 0, "مستوى المبيعات اللي عنده الربح يساوي صفر."),
        TermQuestion("«المصروفات المستحقة»؟", listOf("Prepayments", "Accrued Expenses", "Depreciation", "Provisions"), 1, "مصروف اتحقق ولسه ما اتدفعش."),
        TermQuestion("«المصروفات المقدمة»؟", listOf("Accruals", "Prepaid Expenses", "Payables", "Receivables"), 1, "دفعنا مقدمًا ولسه المنفعة ما اتحققتش بالكامل."),
        TermQuestion("«الإهلاك»؟", listOf("Amortization of goodwill", "Depreciation", "Impairment only", "Revaluation"), 1, "توزيع تكلفة الأصل الثابت على عمره الإنتاجي."),
        TermQuestion("«ميزان المراجعة»؟", listOf("Trial Balance", "Ledger", "Invoice", "Statement of Changes in Equity"), 0, "قائمة بأرصدة الحسابات للتحقق من توازن المدين والدائن."),
        TermQuestion("«التدفق النقدي»؟", listOf("Cash Flow", "Net Income", "Equity", "Inventory Turnover"), 0, "حركة النقد الداخل والخارج خلال فترة."),
        TermQuestion("«هامش الربح الإجمالي»؟", listOf("Net Margin", "Gross Margin", "Operating Expenses", "Cost of Sales"), 1, "المبيعات ناقص تكلفة المبيعات، كنسبة أو قيمة.")
    )

    val journalScenarios = listOf(
        JournalScenario("اشترينا خامات نقدًا بـ5,000 جنيه.", listOf("المخزون", "المبيعات", "رأس المال"), 0, listOf("الموردون", "الخزينة", "الإيرادات"), 1, "المخزون أصل زاد (مدين)، والخزينة نقصت (دائن)."),
        JournalScenario("بعنا بضاعة على الحساب بـ8,000 جنيه.", listOf("الخزينة", "العملاء", "المصروفات"), 1, listOf("المبيعات", "المخزون", "العملاء"), 0, "العملاء مدين لأن لينا فلوس عندهم، والمبيعات دائن."),
        JournalScenario("دفعنا إيجار المحل من البنك 12,000 جنيه.", listOf("مصروف الإيجار", "البنك", "الموردون"), 0, listOf("الإيرادات", "البنك", "رأس المال"), 1, "المصروف مدين، والبنك دائن لأنه نقص."),
        JournalScenario("اشترينا معدات على الحساب من مورد.", listOf("المعدات", "الموردون", "الخزينة"), 0, listOf("المبيعات", "الموردون", "المعدات"), 1, "الأصل زاد مدين، والتزام المورد زاد دائن."),
        JournalScenario("حصّلنا من عميل 3,000 جنيه نقدًا.", listOf("العملاء", "الخزينة", "المبيعات"), 1, listOf("العملاء", "الموردون", "رأس المال"), 0, "الخزينة زادت مدين، ورصيد العميل نقص دائن."),
        JournalScenario("سددنا لمورد 4,000 جنيه من البنك.", listOf("الموردون", "البنك", "المخزون"), 0, listOf("المبيعات", "البنك", "العملاء"), 1, "التزام المورد نقص مدين، والبنك نقص دائن."),
        JournalScenario("أثبتنا مصروف كهرباء مستحق لسه ما اتدفعش.", listOf("مصروف الكهرباء", "الخزينة", "الموردون"), 0, listOf("مصروفات مستحقة", "الإيرادات", "البنك"), 0, "المصروف مدين، والالتزام المستحق دائن."),
        JournalScenario("المالك ضخ 50,000 جنيه نقدًا في الشركة.", listOf("الخزينة", "رأس المال", "المبيعات"), 0, listOf("العملاء", "رأس المال", "الموردون"), 1, "النقد زاد مدين، وحقوق الملكية زادت دائن.")
    )
}
