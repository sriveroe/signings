package com.movicoders.signings.domain.exceptions

import com.movicoders.domain.exceptions.DomainException
import com.movicoders.domain.model.types.Identifier

class PauseTypologyNotFoundException(identifiers: List<Identifier>) :
    DomainException("PauseTypology with id ${identifiers.map { it.id }.joinToString()} not found") {
    constructor(identifier: Identifier) : this(listOf(identifier))
}

class PauseTypologyCreationException() :
    DomainException("PauseTypology creation exception. Failed to create PauseTypology")
