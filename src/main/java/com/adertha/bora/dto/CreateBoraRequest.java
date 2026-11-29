package com.adertha.bora.dto;

import com.adertha.bora.Bora;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBoraRequest(
		@NotBlank @Size(max = Bora.NAME_MAX) String name,
		@Size(max = Bora.VISION_MAX) String vision,
		@Size(max = Bora.DESCRIPTION_MAX) String description) {
}
