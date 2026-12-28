package org.sideichow.gameroomadminapi.dto;

import jakarta.validation.constraints.NotBlank;

public record AdministratorRequestDTO(
        @NotBlank(message = "Username cannot be blank")
        String username,

        @NotBlank(message = "Password cannot be blank")
        String password,

        @NotBlank(message = "Cedula cannot be blank")
        String cedula
) {
}
