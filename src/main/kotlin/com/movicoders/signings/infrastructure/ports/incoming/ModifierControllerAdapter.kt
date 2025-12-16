package com.movicoders.signings.infrastructure.ports.incoming

import com.movicoders.commons.config.serialization.SwaggerConfiguration.Companion.SECURITY_SCHEME_NAME
import com.movicoders.commons.config.serialization.SwaggerExamplesCustomizer
import com.movicoders.domain.model.ROOT_TENANT_ID
import com.movicoders.domain.model.authorization.RequiresRoles
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.domain.model.types.Role
import com.movicoders.signings.domain.model.Modifier
import com.movicoders.signings.domain.ports.incoming.DeleteModifierCommand
import com.movicoders.signings.domain.ports.incoming.ForCreatingModifierPort
import com.movicoders.signings.domain.ports.incoming.ForDeletingModifierPort
import com.movicoders.signings.domain.ports.incoming.ForListingModifierPort
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpMethod
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

private const val VERSION = "v1"

private const val CONTEXT = "modifier"

private const val BASE_PATH = "/$VERSION/$CONTEXT"

@RestController
@Tag(name = "Controller for $CONTEXT")
@SecurityRequirement(name = SECURITY_SCHEME_NAME)
open class ModifierControllerAdapter(
    examples: SwaggerExamplesCustomizer,
    private val create: ForCreatingModifierPort,
    private val delete: ForDeletingModifierPort,
    private val listModifier: ForListingModifierPort
) {

    init {
        examples.put(
            "$BASE_PATH/list",
            HttpMethod.POST,
            listOf(
                SwaggerExamplesCustomizer.SwaggerExample("Not filtered", "$CONTEXT/list_no_filter.json"),
                SwaggerExamplesCustomizer.SwaggerExample("Filtered", "$CONTEXT/list_filter.json"),
                SwaggerExamplesCustomizer.SwaggerExample("Filtering and ordering", "$CONTEXT/list_filter_sort.json"),
                SwaggerExamplesCustomizer.SwaggerExample(
                    "Filtering, ordering and pagination",
                    "$CONTEXT/list_filter_sort_pagination.json"
                )
            )
        )
    }

    @Operation(summary = "Create new $CONTEXT", operationId = "createModifier")
    @ApiResponse(responseCode = "201")
    @PostMapping(
        BASE_PATH,
        produces = [MediaType.APPLICATION_JSON_VALUE],
        consumes = [MediaType.APPLICATION_JSON_VALUE]
    )
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN)
    open fun createModifier(@RequestBody body: CreateModifierCommandDTO): ResponseEntity<ModifierDTO> {
        val response = create.execute(body.toModel())
        return ResponseEntity.status(HttpStatus.CREATED).body(response.let { ModifierDTO.fromModel(it) })
    }

    @Operation(summary = "Delete $CONTEXT", operationId = "deleteModifier")
    @ApiResponse(responseCode = "200")
    @DeleteMapping("$BASE_PATH/{modifier}", produces = [MediaType.APPLICATION_JSON_VALUE])
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN)
    open fun deleteModifier(@PathVariable modifier: Modifier): ResponseEntity<ModifierDTO> {
        val command = DeleteModifierCommand(modifier)
        val response = delete.execute(command)
        return ResponseEntity.ok(ModifierDTO.fromModel(response))
    }

    @Operation(summary = "List $CONTEXT by filter, sorting and/or pagination", operationId = "listModifiers")
    @ApiResponse(responseCode = "200")
    @PostMapping(
        "$BASE_PATH/list",
        produces = [MediaType.APPLICATION_JSON_VALUE],
        consumes = [MediaType.APPLICATION_JSON_VALUE]
    )
    open fun listModifiers(
        @RequestBody body: ListModifierCommandDTO,
        @RequestHeader(
            TenantContext.TENANT_ID_HEADER,
            defaultValue = ROOT_TENANT_ID
        ) tenantHeader: String,
    ): ResponseEntity<Page<ModifierDTO>> {
        val response = listModifier.execute(body)
        return ResponseEntity.ok(response.withContent { value ->
            ModifierDTO.fromModel(value)
        })
    }
}