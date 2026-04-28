package org.example.hnk24cntt3_doanvietanh_004.service;

import org.example.hnk24cntt3_doanvietanh_004.model.entity.Spacecraft;
import org.example.hnk24cntt3_doanvietanh_004.repository.SpacecraftRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SpacecraftService {

    @Autowired
    private SpacecraftRepository repository;

    public Page<Spacecraft> getAllWithPaginationAndSearch(String keyword, Pageable pageable) {
        if (keyword != null && !keyword.isEmpty()) {
            return repository.searchByKeyword(keyword, pageable);
        }
        return repository.findAll(pageable);
    }

    public void save(Spacecraft spacecraft) {
        repository.save(spacecraft);
    }

    public Spacecraft getById(Long id) {
        Optional<Spacecraft> optional = repository.findById(id);
        return optional.orElse(null);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}