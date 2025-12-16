package com.movicoders.signings.infrastructure.ports.incoming

import com.movicoders.commons.config.serialization.SwaggerConfiguration.Companion.SECURITY_SCHEME_NAME
import com.movicoders.commons.config.serialization.SwaggerExamplesCustomizer
import com.movicoders.domain.model.ROOT_TENANT_ID
import com.movicoders.domain.model.authorization.RequiresRoles
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.domain.model.types.Identifier
import com.movicoders.domain.model.types.Role
import com.movicoders.signings.domain.ports.incoming.*
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpMethod
import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

private const val VERSION = "v1"

private const val CONTEXT = "pause-typology"

private const val BASE_PATH = "/$VERSION/$CONTEXT"

@RestController
@Tag(name = "Controller for $CONTEXT")
@SecurityRequirement(name = SECURITY_SCHEME_NAME)
open class PauseTypologyControllerAdapter(
    examples: SwaggerExamplesCustomizer,
    private val create: ForCreatingPauseTypologyPort,
    private val delete: ForDeletingPauseTypologyPort,
    private val update: ForUpdatingPauseTypologyPort,
    private val getPauseTypology: ForGettingPauseTypologyPort,
    private val listPauseTypology: ForListingPauseTypologyPort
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

    @Operation(summary = "Create new $CONTEXT", operationId = "createPauseTypology")
    @ApiResponse(responseCode = "201")
    @PostMapping(
        BASE_PATH,
        produces = [MediaType.APPLICATION_JSON_VALUE],
        consumes = [MediaType.APPLICATION_JSON_VALUE]
    )
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN)
    open fun createPauseTypology(@RequestBody body: CreatePauseTypologyCommandDTO): ResponseEntity<Identifier> {
        val response = create.execute(body.toModel())
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @Operation(summary = "Update $CONTEXT", operationId = "updatePauseTypology")
    @ApiResponse(responseCode = "200")
    @PutMapping(
        "$BASE_PATH/{id}",
        produces = [MediaType.APPLICATION_JSON_VALUE],
        consumes = [MediaType.APPLICATION_JSON_VALUE]
    )
    open fun updatePauseTypology(
        @PathVariable id: UUID,
        @RequestBody body: UpdatePauseTypologyCommandDTO
    ): ResponseEntity<PauseTypologyDTO> {
        val response = update.execute(body.withId(id).toModel())
        return ResponseEntity.ok(PauseTypologyDTO.fromModel(response))
    }

    @Operation(summary = "Delete $CONTEXT", operationId = "deletePauseTypology")
    @ApiResponse(responseCode = "200")
    @DeleteMapping("$BASE_PATH/{id}", produces = [MediaType.APPLICATION_JSON_VALUE])
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN)
    open fun deletePauseTypology(@PathVariable id: UUID): ResponseEntity<PauseTypologyDTO> {
        val command = DeletePauseTypologyCommand(Identifier(id))
        val response = delete.execute(command)
        return ResponseEntity.ok(PauseTypologyDTO.fromModel(response))
    }

    @Operation(summary = "Get $CONTEXT by id", operationId = "findPauseTypologyById")
    @ApiResponse(responseCode = "200")
    @GetMapping("$BASE_PATH/{id}", produces = [MediaType.APPLICATION_JSON_VALUE])
    open fun findById(
        @PathVariable id: UUID
    ): ResponseEntity<PauseTypologyDTO> {
        try {
            val command = GetPauseTypologyCommand(Identifier(id))
            val response = getPauseTypology.execute(command)
            return ResponseEntity.ok(PauseTypologyDTO.fromModel(response))
        } catch (_: Exception) {
            return ResponseEntity.notFound().build()
        }
    }

    @Operation(summary = "List $CONTEXT by filter, sorting and/or pagination", operationId = "listPauseTypologies")
    @ApiResponse(responseCode = "200")
    @PostMapping(
        "$BASE_PATH/list",
        produces = [MediaType.APPLICATION_JSON_VALUE],
        consumes = [MediaType.APPLICATION_JSON_VALUE]
    )
    open fun listPauseTypologies(
        @RequestBody body: ListPauseTypologyCommandDTO,
        @RequestHeader(
            TenantContext.TENANT_ID_HEADER,
            defaultValue = ROOT_TENANT_ID
        ) tenantHeader: String, //Not sure if needed, probably the filter will take it, no need to bind it to the context
    ): ResponseEntity<Page<PauseTypologyDTO>> {
        val response = listPauseTypology.execute(body)
        return ResponseEntity.ok(response.withContent { value ->
            PauseTypologyDTO.fromModel(value)
        })
    }
}