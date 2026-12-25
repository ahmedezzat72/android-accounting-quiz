package com.ahmedezzat.accountingquiz

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ahmedezzat.accountingquiz.data.QuizData
import com.ahmedezzat.accountingquiz.logic.Calculators
import java.util.Locale

private val Teal = Color(0xFF0F766E)
private val Cream = Color(0xFFFFFBEB)
private val Clay = Color(0xFFC2410C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = lightColorScheme(primary = Teal, background = Cream, secondary = Clay)) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                        AccountingQuizApp()
                    }
                }
            }
        }
    }
}

private enum class Screen { HOME, TERMS, JOURNAL, CALCULATORS }

@Composable
private fun AccountingQuizApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("score", Context.MODE_PRIVATE) }
    var screen by rememberSaveable { mutableStateOf(Screen.HOME) }
    var score by rememberSaveable { mutableIntStateOf(prefs.getInt("score", 0)) }
    var bestStreak by rememberSaveable { mutableIntStateOf(prefs.getInt("bestStreak", 0)) }
    var streak by rememberSaveable { mutableIntStateOf(0) }

    fun award(correct: Boolean) {
        if (correct) {
            score += Calculators.pointsFor(streak)
            streak += 1
            if (streak > bestStreak) bestStreak = streak
        } else {
            streak = 0
        }
        prefs.edit().putInt("score", score).putInt("bestStreak", bestStreak).apply()
    }

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("محاسب شاطر", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = Teal)
        Text("Accounting Quiz · لعبة وحاسبات محاسبية سريعة", color = Clay, fontWeight = FontWeight.SemiBold)
        ScoreBar(score = score, streak = streak, bestStreak = bestStreak)

        when (screen) {
            Screen.HOME -> HomeScreen(onOpen = { screen = it })
            Screen.TERMS -> TermsQuiz(onAnswer = ::award, onBack = { screen = Screen.HOME })
            Screen.JOURNAL -> JournalGame(onAnswer = ::award, onBack = { screen = Screen.HOME })
            Screen.CALCULATORS -> CalculatorsScreen(onBack = { screen = Screen.HOME })
        }
    }
}

@Composable
private fun ScoreBar(score: Int, streak: Int, bestStreak: Int) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("النقاط: $score", fontWeight = FontWeight.Bold)
            Text("سلسلة صح: $streak")
            Text("أفضل سلسلة: $bestStreak")
        }
    }
}

@Composable
private fun HomeScreen(onOpen: (Screen) -> Unit) {
    Text("اتعلم مصطلحات المحاسبة بالإنجليزي، العب مدين ودائن، واحسب نسب المطاعم بسرعة. كل البيانات تعليمية افتراضية.")
    MenuButton("اختبار المصطلحات", "سؤال بالعربي واختيارات بالإنجليزي") { onOpen(Screen.TERMS) }
    MenuButton("لعبة القيد اليومي", "اختار الحساب المدين والحساب الدائن") { onOpen(Screen.JOURNAL) }
    MenuButton("حاسبات سريعة", "Food Cost وPrime Cost ونقطة التعادل") { onOpen(Screen.CALCULATORS) }
    Spacer(Modifier.height(8.dp))
    Text("تطبيق تعليمي وبورتفوليو من أحمد عزت أحمد — بدون تسجيل دخول أو إعلانات أو مدفوعات.", fontSize = 13.sp)
}

@Composable
private fun MenuButton(title: String, subtitle: String, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, fontSize = 13.sp)
        }
    }
}

@Composable
private fun TermsQuiz(onAnswer: (Boolean) -> Unit, onBack: () -> Unit) {
    var index by rememberSaveable { mutableIntStateOf(0) }
    var picked by rememberSaveable { mutableIntStateOf(-1) }
    val question = QuizData.termQuestions[index % QuizData.termQuestions.size]

    Text("اختبار المصطلحات", fontSize = 24.sp, fontWeight = FontWeight.Bold)
    Text("سؤال ${(index % QuizData.termQuestions.size) + 1} من ${QuizData.termQuestions.size}")
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(question.arabicPrompt, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            question.choices.forEachIndexed { i, choice ->
                OutlinedButton(
                    onClick = {
                        if (picked == -1) {
                            picked = i
                            onAnswer(i == question.correctIndex)
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text(choice) }
            }
            if (picked != -1) {
                Text(
                    if (picked == question.correctIndex) "صح! أحسنت." else "غلط. الصح: ${question.choices[question.correctIndex]}",
                    color = if (picked == question.correctIndex) Teal else Clay,
                    fontWeight = FontWeight.Bold
                )
                Text(question.explanationAr)
                Button(onClick = { index += 1; picked = -1 }, modifier = Modifier.fillMaxWidth()) { Text("السؤال اللي بعده") }
            }
        }
    }
    OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("رجوع للرئيسية") }
}

@Composable
private fun JournalGame(onAnswer: (Boolean) -> Unit, onBack: () -> Unit) {
    var index by rememberSaveable { mutableIntStateOf(0) }
    var debitPicked by rememberSaveable { mutableIntStateOf(-1) }
    var creditPicked by rememberSaveable { mutableIntStateOf(-1) }
    var checked by rememberSaveable { mutableStateOf(false) }
    val scenario = QuizData.journalScenarios[index % QuizData.journalScenarios.size]

    Text("لعبة القيد اليومي: مدين / دائن", fontSize = 24.sp, fontWeight = FontWeight.Bold)
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(scenario.storyAr, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
            Text("الحساب المدين (Debit):", fontWeight = FontWeight.Bold, color = Teal)
            scenario.debitChoices.forEachIndexed { i, choice ->
                OutlinedButton(onClick = { if (!checked) debitPicked = i }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (debitPicked == i) "✓ $choice" else choice)
                }
            }
            Text("الحساب الدائن (Credit):", fontWeight = FontWeight.Bold, color = Clay)
            scenario.creditChoices.forEachIndexed { i, choice ->
                OutlinedButton(onClick = { if (!checked) creditPicked = i }, modifier = Modifier.fillMaxWidth()) {
                    Text(if (creditPicked == i) "✓ $choice" else choice)
                }
            }
            if (!checked) {
                Button(
                    onClick = {
                        checked = true
                        onAnswer(debitPicked == scenario.correctDebitIndex && creditPicked == scenario.correctCreditIndex)
                    },
                    enabled = debitPicked != -1 && creditPicked != -1,
                    modifier = Modifier.fillMaxWidth()
                ) { Text("تأكيد القيد") }
            } else {
                val correct = debitPicked == scenario.correctDebitIndex && creditPicked == scenario.correctCreditIndex
                Text(
                    if (correct) "قيد صح ومتوازن!" else "راجع القيد: مدين ${scenario.debitChoices[scenario.correctDebitIndex]} / دائن ${scenario.creditChoices[scenario.correctCreditIndex]}",
                    color = if (correct) Teal else Clay,
                    fontWeight = FontWeight.Bold
                )
                Text(scenario.explanationAr)
                Button(
                    onClick = { index += 1; debitPicked = -1; creditPicked = -1; checked = false },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("قيد جديد") }
            }
        }
    }
    OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("رجوع للرئيسية") }
}

@Composable
private fun CalculatorsScreen(onBack: () -> Unit) {
    var foodCost by rememberSaveable { mutableStateOf("") }
    var foodSales by rememberSaveable { mutableStateOf("") }
    var laborCost by rememberSaveable { mutableStateOf("") }
    var sales by rememberSaveable { mutableStateOf("") }
    var fixedCosts by rememberSaveable { mutableStateOf("") }
    var variablePercent by rememberSaveable { mutableStateOf("") }

    Text("حاسبات سريعة", fontSize = 24.sp, fontWeight = FontWeight.Bold)

    CalcCard("نسبة تكلفة الأكل Food Cost %") {
        NumberField("تكلفة الأكل (جنيه)", foodCost) { foodCost = it }
        NumberField("مبيعات الأكل (جنيه)", foodSales) { foodSales = it }
        ResultText(Calculators.foodCostPercent(foodCost.toDoubleOrNull() ?: -1.0, foodSales.toDoubleOrNull() ?: 0.0), "%")
    }
    CalcCard("نسبة التكلفة الأساسية Prime Cost %") {
        NumberField("تكلفة الأكل (جنيه)", foodCost) { foodCost = it }
        NumberField("تكلفة العمالة (جنيه)", laborCost) { laborCost = it }
        NumberField("إجمالي المبيعات (جنيه)", sales) { sales = it }
        ResultText(
            Calculators.primeCostPercent(foodCost.toDoubleOrNull() ?: -1.0, laborCost.toDoubleOrNull() ?: -1.0, sales.toDoubleOrNull() ?: 0.0),
            "%"
        )
    }
    CalcCard("مبيعات نقطة التعادل Break-even") {
        NumberField("التكاليف الثابتة الشهرية (جنيه)", fixedCosts) { fixedCosts = it }
        NumberField("نسبة التكلفة المتغيرة من المبيعات %", variablePercent) { variablePercent = it }
        ResultText(Calculators.breakEvenSales(fixedCosts.toDoubleOrNull() ?: -1.0, variablePercent.toDoubleOrNull() ?: 100.0), " جنيه مبيعات")
    }
    OutlinedButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) { Text("رجوع للرئيسية") }
}

@Composable
private fun CalcCard(title: String, content: @Composable () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, fontSize = 19.sp, fontWeight = FontWeight.Bold, color = Teal)
            content()
        }
    }
}

@Composable
private fun NumberField(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = { onChange(it.filter { c -> c.isDigit() || c == '.' }) },
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
private fun ResultText(value: Double?, suffix: String) {
    Text(
        if (value == null) "دخّل أرقام صحيحة عشان تظهر النتيجة." else "النتيجة: ${String.format(Locale.US, "%,.2f", value)}$suffix",
        fontWeight = FontWeight.Bold,
        color = if (value == null) Clay else Teal
    )
}
