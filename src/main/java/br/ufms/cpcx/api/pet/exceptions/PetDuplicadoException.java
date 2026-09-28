package br.ufms.cpcx.api.pet.exceptions;

public class PetDuplicadoException extends RuntimeException {
    public PetDuplicadoException(String message) {
        super(message);
    }
}
