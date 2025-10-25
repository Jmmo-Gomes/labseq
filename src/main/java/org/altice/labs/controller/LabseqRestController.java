package org.altice.labs.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.altice.labs.service.LabseqCalculatorService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;

@Path("/labseq")
public class LabseqRestController {

    private static final String POSITIVE_REGEX = "\\d+";

    @Inject
    LabseqCalculatorService service;

    @GET
    @Path("/{n}")
    @Produces(MediaType.TEXT_PLAIN)
    @Operation(
            summary = "Get labseq value by index",
            description = "Returns the value l(n) of the labseq sequence where l(0)=0, l(1)=1, l(2)=0, l(3)=1 and for n≥4, l(n)=l(n-4)+l(n-3)."
    )
    @APIResponse(
            responseCode = "200",
            description = "The labseq value as plain text",
            content = @Content(
                    mediaType = "text/plain",
                    schema = @Schema(type = SchemaType.STRING, example = "7")
            )
    )
    @APIResponse(
            responseCode = "400",
            description = "Invalid index or index too large",
            content = @Content(
                    mediaType = "text/plain",
                    schema = @Schema(type = SchemaType.STRING, example = "n must be a non-negative integer")
            )
    )
    public Response getLabseq(
            @Parameter(
                    name = "n",
                    description = "Non-negative integer index of the labseq value to return",
                    required = true,
                    example = "14",
                    schema = @Schema(type = SchemaType.INTEGER, format = "int32", minimum = "0")
            )
            @PathParam("n") String number) {
        if (number == null || !number.matches(POSITIVE_REGEX)) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("n must be a non-negative integer").build();
        }
        int n;
        try {
            n = Integer.parseInt(number);
        } catch (NumberFormatException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("n is too large").build();
        }

        String value = service.getLabSeq(n);
        return Response.ok(value).build();
    }
}
