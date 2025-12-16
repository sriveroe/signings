package com.movicoders.signings.infrastructure.ports.incoming

import com.movicoders.commons.config.serialization.SwaggerConfiguration.Companion.SECURITY_SCHEME_NAME
import com.movicoders.commons.config.serialization.SwaggerExamplesCustomizer
import com.movicoders.domain.model.ROOT_TENANT_ID
import com.movicoders.domain.model.authorization.RequiresRoles
import com.movicoders.domain.model.filtering.Page
import com.movicoders.domain.model.tenancy.TenantContext
import com.movicoders.domain.model.types.Identifier
import com.movicoders.domain.model.types.Role
import com.movicoders.signings.application.ForGettingSigningPort
import com.movicoders.signings.domain.ports.incoming.*
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.security.SecurityRequirement
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpMethod
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalDateTime
import java.util.*

private const val VERSION = "v1"

private const val CONTEXT = "signing"

private const val BASE_PATH = "/$VERSION/$CONTEXT"


@RestController
@Tag(name = "Controller for $CONTEXT")
@SecurityRequirement(name = SECURITY_SCHEME_NAME)
open class SigningControllerAdapter constructor(
    examples: SwaggerExamplesCustomizer,
    private val create: ForCreatingSigningPort,
    private val delete: ForDeletingSigningPort,
    private val update: ForUpdatingSigningPort,
    private val getSigning: ForGettingSigningPort,
    private val listSigning: ForListingSigningPort,
    private val getSigningsByUserAndRange: ForGettingSigningsByUserAndRangePort,
    private val getSigningHistory: ForGettingSigningHistoryPort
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

    @Operation(summary = "Create new $CONTEXT")
    @ApiResponse(responseCode = "201")
    @PostMapping(BASE_PATH)
    open fun createSigning(@RequestBody body: CreateSigningCommandDTO): ResponseEntity<Identifier> {
        val command = body.toModel()
        val response = create.execute(command)
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @Operation(summary = "Update $CONTEXT")
    @ApiResponse(responseCode = "200")
    @PutMapping("$BASE_PATH/{id}")
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN)
    open fun updateSigning(
        @PathVariable id: UUID,
        @RequestBody body: UpdateSigningCommandDTO
    ): ResponseEntity<SigningDTO> {
        val command = body.withId(id).toModel()
        val response = update.execute(command)
        return ResponseEntity.status(HttpStatus.OK).body(SigningDTO.fromModel(response))
    }

    @Operation(summary = "Delete $CONTEXT")
    @ApiResponse(responseCode = "200")
    @DeleteMapping("$BASE_PATH/{id}")
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN)
    open fun deleteSigning(@PathVariable id: UUID): ResponseEntity<SigningDTO> {
        val response = delete.execute(DeleteSigningCommand(Identifier(id)))
        return ResponseEntity.status(HttpStatus.OK).body(SigningDTO.fromModel(response))
    }

    @Operation(summary = "Get $CONTEXT by id")
    @ApiResponse(responseCode = "200")
    @GetMapping("$BASE_PATH/{id}")
    open fun findById(@PathVariable id: UUID): ResponseEntity<SigningDTO> {
        try {
            val response = getSigning.execute(GetSigningByIdCommand(Identifier(id)))
            return ResponseEntity.status(HttpStatus.OK).body(SigningDTO.fromModel(response))
        } catch (_: Exception) {
            return ResponseEntity.notFound().build()
        }
    }

    @Operation(summary = "Get $CONTEXT by user id")
    @ApiResponse(responseCode = "200")
    @GetMapping(BASE_PATH)
    open fun findByUser(
        @RequestParam(required = true) user: UUID
    ): ResponseEntity<List<SigningDTO>> {
        try {
            val response = getSigning.execute(GetSigningsByUserCommand(Identifier(user)))
            return ResponseEntity.ok(response.map { SigningDTO.fromModel(it) })
        } catch (_: Exception) {
            return ResponseEntity.notFound().build()
        }
    }

    @Operation(summary = "List $CONTEXT by filter, sorting and/or pagination")
    @ApiResponse(responseCode = "200")
    @PostMapping("$BASE_PATH/list")
    @RequiresRoles(Role.SUPER_ADMIN, Role.ADMIN, Role.USER)
    open fun listSignings(
        @RequestBody body: ListSigningCommandDTO,
        @RequestHeader(
            TenantContext.TENANT_ID_HEADER,
            defaultValue = ROOT_TENANT_ID
        ) tenantHeader: String,
    ): ResponseEntity<Page<ListSigningDTO>> {
        val response = listSigning.execute(body)
        return ResponseEntity.ok(response.withContent {
            ListSigningDTO.fromModel(it)
        })
    }

    @PostMapping("$BASE_PATH/by-user-and-range/{userId}")
    open fun findByUserAndRangePost(
        @PathVariable userId: UUID,
        @RequestBody body: RangeDTO
    ): ResponseEntity<List<SigningGroupDTO>> {

        val command = GetSigningsByUserAndRangeCommand(
            userId = Identifier(userId),
            start = body.start,
            end = body.end
        )

        val result = getSigningsByUserAndRange.execute(command)

        val groups = result
            .groupBy { Pair(it.signingTimestamp, it.signingType) }
            .map { (_, signings) ->

                val ordered = signings.sortedByDescending { it.actionTimestamp }

                SigningGroupDTO(
                    lastSigning = SigningDTO.fromModel(ordered.first()),
                    oldSignings = ordered.drop(1).map { SigningDTO.fromModel(it) }
                )
            }
        return ResponseEntity.ok(groups)
    }

    @PostMapping("$BASE_PATH/history/{signingGroupId}")
    open fun getSigningHistory(
        @PathVariable signingGroupId: UUID
    ): ResponseEntity<List<SigningDTO>> {

        val command = GetSigningHistoryCommand(
            signingGroupId = Identifier(signingGroupId)
        )

        val result = getSigningHistory.execute(command)

        return ResponseEntity.ok(
            result.map { SigningDTO.fromModel(it) }
        )
    }


}

data class RangeDTO(
    val start: LocalDateTime = LocalDateTime.MIN,
    val end: LocalDateTime = LocalDateTime.MAX
)