package br.ufms.cpcx.api.pet.exceptions;

import br.ufms.cpcx.api.pet.dtos.ErroDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

@ControllerAdvice
public class ClinicaException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(PetDuplicadoException.class)
    public final ResponseEntity<ErroDTO> handlePetDuplicadoException(Exception e) {
        var erro = new ErroDTO(new Date(), HttpStatus.CONFLICT.value(), e.getMessage());
        return new ResponseEntity<>(erro, HttpStatus.CONFLICT);
    }
}