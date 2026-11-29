package com.adertha.bora;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.adertha.bora.dto.BoraResponse;
import com.adertha.bora.dto.CreateBoraRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/boras")
public class BoraController {

	private final BoraService boraService;

	public BoraController(BoraService boraService) {
		this.boraService = boraService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public BoraResponse create(@Valid @RequestBody CreateBoraRequest request) {
		return boraService.create(request);
	}

	@GetMapping
	public List<BoraResponse> list() {
		return boraService.list();
	}

}
