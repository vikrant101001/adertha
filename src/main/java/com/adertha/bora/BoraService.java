package com.adertha.bora;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.adertha.bora.dto.BoraResponse;
import com.adertha.bora.dto.CreateBoraRequest;
import com.adertha.bora.exception.BoraNameTakenException;
import com.adertha.user.CurrentUser;

@Service
public class BoraService {

	private final BoraRepository boraRepository;
	private final CurrentUser currentUser;

	public BoraService(BoraRepository boraRepository, CurrentUser currentUser) {
		this.boraRepository = boraRepository;
		this.currentUser = currentUser;
	}

	@Transactional
	public BoraResponse create(CreateBoraRequest request) {
		String name = request.name().strip();
		if (boraRepository.existsByNameIgnoreCase(name)) {
			throw new BoraNameTakenException(name);
		}
		Bora bora = new Bora(name, request.vision(), request.description(), currentUser.username());
		return BoraResponse.from(boraRepository.save(bora));
	}

	@Transactional(readOnly = true)
	public List<BoraResponse> list() {
		return boraRepository.findAll(Sort.by("createdAt")).stream().map(BoraResponse::from).toList();
	}

}
