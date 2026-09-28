package br.ufms.cpcx.api.pet.dtos;

import java.util.Date;

public record ErroDTO (Date timestamp, int status, String message) {
}
