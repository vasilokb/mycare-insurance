package ru.astondevs.mycare.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.assertj.core.api.Assertions.assertThat;

class DocumentNotFoundExceptionTest {

    @Test
    void hasResponseStatus404_onClass() {
        ResponseStatus rs = DocumentNotFoundException.class.getAnnotation(ResponseStatus.class);
        assertThat(rs).isNotNull();
        assertThat(rs.value()).isEqualTo(HttpStatus.NOT_FOUND);
    }

    @Test
    void getStatus_returns404() {
        var ex = new DocumentNotFoundException("x");
        assertThat(ex.getStatus()).isEqualTo(HttpStatus.NOT_FOUND);
    }
}
