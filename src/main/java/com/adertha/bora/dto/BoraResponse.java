package com.adertha.bora.dto;

import java.time.Instant;
import java.util.UUID;

import com.adertha.bora.Bora;

public record BoraResponse(
		UUID id,
		String name,
		String vision,
		String description,
		String createdBy,
		Instant createdAt,
		Instant updatedAt) {

	public static BoraResponse from(Bora bora) {
		return new BoraResponse(bora.getId(), bora.getName(), bora.getVision(), bora.getDescription(),
				bora.getCreatedBy(), bora.getCreatedAt(), bora.getUpdatedAt());
	}

}
