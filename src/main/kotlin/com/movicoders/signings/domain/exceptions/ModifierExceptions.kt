package com.movicoders.signings.domain.exceptions

import com.movicoders.domain.exceptions.DomainException
import com.movicoders.signings.domain.model.Modifier

class ModifierNotFoundException(modifiers: List<Modifier>) :
    DomainException("Modifier ${modifiers.joinToString()} not found") {
    constructor(modifiers: Modifier) : this(listOf(modifiers))
}

class ModifierCreationException() :
    DomainException("Modifier creation exception. Failed to create Modifier")
