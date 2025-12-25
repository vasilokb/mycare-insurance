package ru.astondevs.mycare.exception

// src/test/kotlin/ru/astondevs/mycare/exception/ExceptionsHttpStatusTest.kt
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.TestInstance
import org.junit.jupiter.api.TestInstance.Lifecycle.PER_CLASS
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus
import java.lang.reflect.Constructor

@TestInstance(PER_CLASS)
class ExceptionsNotFoundHttpStatusTest {

    data class Case(
        val clazz: Class<out RuntimeException>,
        val expectedStatus: HttpStatus = HttpStatus.NOT_FOUND
    )

    fun cases() = listOf(
        Case(AgreementNotFoundException::class.java),
        Case(CargoNotFoundException::class.java),
        Case(ClaimNotFoundException::class.java),
        Case(ConstructionInstallationNotFoundException::class.java),
        Case(InsuranceNotFoundException::class.java),
    )

    @ParameterizedTest(name = "[{index}] @ResponseStatus у {0} == NOT_FOUND")
    @MethodSource("cases")
    @DisplayName("Аннотация @ResponseStatus содержит HttpStatus.NOT_FOUND")
    fun annotationContainsNotFoundStatus(case: Case) {
        val ann = case.clazz.getAnnotation(ResponseStatus::class.java)
        assertThat(ann).isNotNull
        assertThat(ann.value).isEqualTo(case.expectedStatus)
    }

    @ParameterizedTest(name = "[{index}] getStatus() у {0} == NOT_FOUND")
    @MethodSource("cases")
    @DisplayName("Метод getStatus() возвращает HttpStatus.NOT_FOUND")
    fun getStatusReturnsNotFound(case: Case) {
        val ex = newWithMessage(case.clazz, "test message")
        val status = ex.javaClass.getMethod("getStatus").invoke(ex) as HttpStatus
        assertThat(status).isEqualTo(case.expectedStatus)
    }

    /** Универсально создаём экземпляр исключения: ожидается конструктор (String). */
    private fun <T : RuntimeException> newWithMessage(
        clazz: Class<T>,
        message: String
    ): T {
        val ctor: Constructor<T> = clazz.getConstructor(String::class.java)
        return ctor.newInstance(message)
    }
}

