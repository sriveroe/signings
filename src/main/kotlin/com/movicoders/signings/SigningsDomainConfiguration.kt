package com.movicoders.signings

import com.movicoders.signings.application.*
import com.movicoders.signings.domain.ports.incoming.*
import com.movicoders.signings.domain.ports.outgoing.ModifierPersistencePort
import com.movicoders.signings.domain.ports.outgoing.PauseTypologyPersistencePort
import com.movicoders.signings.domain.ports.outgoing.SigningPersistencePort
import com.movicoders.signings.infrastructure.ports.outgoing.*
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
open class SigningsDomainConfiguration {

    @Bean
    open fun signingPersistencePort(signingPersistencePort: SigningRepository): SigningPersistencePort {
        return SigningPersistenceAdapter(signingPersistencePort)
    }


    @Bean
    open fun forCreatingSigning(signingPersistencePort: SigningPersistencePort): ForCreatingSigningPort {
        return CreateSigningUseCase(signingPersistencePort)
    }

    @Bean
    open fun forDeletingSigning(signingPersistencePort: SigningPersistencePort): ForDeletingSigningPort {
        return DeleteSigningUseCase(signingPersistencePort)
    }


    @Bean
    open fun forListingSigning(signingPersistencePort: SigningPersistencePort): ForListingSigningPort {
        return ListSigningUseCase(signingPersistencePort)
    }


    @Bean
    open fun forGettingSigningHistoryPort(signingPersistencePort: SigningPersistencePort): ForGettingSigningHistoryPort {
        return GetSigningHistoryUseCase(signingPersistencePort)
    }

    @Bean
    open fun forUpdatingSigning(signingPersistencePort: SigningPersistencePort): ForUpdatingSigningPort {
        return UpdateSigningUseCase(signingPersistencePort)
    }

    @Bean
    open fun getSigningUseCase(
        signingPersistencePort: SigningPersistencePort
    ): ForGettingSigningPort = GetSigningUseCase(signingPersistencePort)

    @Bean
    open fun getSigningsByUserAndRangeUseCase(
        signingPersistencePort: SigningPersistencePort
    ): ForGettingSigningsByUserAndRangePort = GetSigningsByUserAndRangeUseCase(signingPersistencePort)


    @Bean
    open fun pauseTypologyPersistencePort(persistencePort: PauseTypologyRepository): PauseTypologyPersistencePort {
        return PauseTypologyPersistenceAdapter(persistencePort)
    }

    @Bean
    open fun forCreatePauseTypology(pauseTypologyPersistencePort: PauseTypologyPersistencePort): ForCreatingPauseTypologyPort {
        return CreatePauseTypologyUseCase(pauseTypologyPersistencePort)
    }

    @Bean
    open fun forUpdatePauseTypology(persistencePort: PauseTypologyPersistencePort): ForUpdatingPauseTypologyPort {
        return UpdatePauseTypologyUseCase(persistencePort)
    }

    @Bean
    open fun forDeletePauseTypology(pauseTypologyPersistencePort: PauseTypologyPersistencePort): ForDeletingPauseTypologyPort {
        return DeletePauseTypologyUseCase(pauseTypologyPersistencePort)
    }

    @Bean
    open fun listPauseTypology(persistencePort: PauseTypologyPersistencePort): ForListingPauseTypologyPort {
        return ListPauseTypologyUseCase(persistencePort)
    }

    @Bean
    open fun forGettingPauseTypology(persistencePort: PauseTypologyPersistencePort): ForGettingPauseTypologyPort {
        return GetPauseTypologyUseCase(persistencePort)
    }

    @Bean
    open fun modifierPersistencePort(persistencePort: ModifierRepository): ModifierPersistencePort {
        return ModifierPersistenceAdapter(persistencePort)
    }

    @Bean
    open fun forCreateModifier(persistencePort: ModifierPersistencePort): ForCreatingModifierPort {
        return CreateModifierUseCase(persistencePort)
    }

    @Bean
    open fun forDeleteModifier(persistencePort: ModifierPersistencePort): ForDeletingModifierPort {
        return DeleteModifierUseCase(persistencePort)
    }

    @Bean
    open fun listModifier(persistencePort: ModifierPersistencePort): ForListingModifierPort {
        return ListModifierUseCase(persistencePort)
    }

}