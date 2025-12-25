package ru.astondevs.mycare.exception

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus
import ru.astondevs.mycare.starterexceptionhandler.exception.marker.LoggableAsWarning

@ResponseStatus(value = HttpStatus.NOT_FOUND)
class AgreementNotFoundException(message: String) : RuntimeException(message), LoggableAsWarning{
    override fun getStatus(): HttpStatus = HttpStatus.NOT_FOUND
    }
