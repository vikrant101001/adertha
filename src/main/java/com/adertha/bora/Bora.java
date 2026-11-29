package com.adertha.bora;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

/** A Bora is a project in Adertha. */
@Entity
public class Bora {

	public static final int NAME_MAX = 100;
	public static final int VISION_MAX = 500;
	public static final int DESCRIPTION_MAX = 5000;

	// UUID, not an auto-increment number, so Boras from different PCs never clash if shared later.
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(nullable = false, unique = true, length = NAME_MAX)
	private String name;

	@Column(length = VISION_MAX)
	private String vision;

	@Column(length = DESCRIPTION_MAX)
	private String description;

	@Column(nullable = false, updatable = false)
	private String createdBy;

	@Column(nullable = false, updatable = false)
	private Instant createdAt;

	@Column(nullable = false)
	private Instant updatedAt;

	protected Bora() {
		// for JPA
	}

	public Bora(String name, String vision, String description, String createdBy) {
		this.name = name;
		this.vision = vision;
		this.description = description;
		this.createdBy = createdBy;
	}

	// Set at save time (not at DB flush), so the create response already has them.
	@PrePersist
	void onCreate() {
		createdAt = updatedAt = Instant.now();
	}

	@PreUpdate
	void onUpdate() {
		updatedAt = Instant.now();
	}

	public UUID getId() { return id; }
	public String getName() { return name; }
	public String getVision() { return vision; }
	public String getDescription() { return description; }
	public String getCreatedBy() { return createdBy; }
	public Instant getCreatedAt() { return createdAt; }
	public Instant getUpdatedAt() { return updatedAt; }

}
