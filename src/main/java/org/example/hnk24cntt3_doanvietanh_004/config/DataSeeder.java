package org.example.hnk24cntt3_doanvietanh_004.config;

import org.example.hnk24cntt3_doanvietanh_004.model.entity.Spacecraft;
import org.example.hnk24cntt3_doanvietanh_004.repository.SpacecraftRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private SpacecraftRepository repository;

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            repository.save(new Spacecraft("Apollo 11", "NASA", LocalDate.of(1969, 7, 16)));
            repository.save(new Spacecraft("Falcon 9", "SpaceX", LocalDate.of(2010, 6, 4)));
            repository.save(new Spacecraft("Vostok 1", "Soviet Space Program", LocalDate.of(1961, 4, 12)));
            repository.save(new Spacecraft("Space Shuttle Discovery", "NASA", LocalDate.of(1984, 8, 30)));
            repository.save(new Spacecraft("Crew Dragon", "SpaceX", LocalDate.of(2019, 3, 2)));
            repository.save(new Spacecraft("Soyuz MS-01", "Roscosmos", LocalDate.of(2016, 7, 7)));
            repository.save(new Spacecraft("Sputnik 1", "Soviet Space Program", LocalDate.of(1957, 10, 4)));
            repository.save(new Spacecraft("Starship SN15", "SpaceX", LocalDate.of(2021, 5, 5)));
            repository.save(new Spacecraft("Shenzhou 5", "CNSA", LocalDate.of(2003, 10, 15)));
            repository.save(new Spacecraft("New Shepard", "Blue Origin", LocalDate.of(2015, 4, 29)));
            repository.save(new Spacecraft("Voyager 1", "NASA", LocalDate.of(1977, 9, 5)));
        }
    }
}