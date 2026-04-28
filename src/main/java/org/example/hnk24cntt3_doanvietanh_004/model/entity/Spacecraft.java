package org.example.hnk24cntt3_doanvietanh_004.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Table(name = "spacecraft")
public class Spacecraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Ten tau khong duoc de trong")
    @Size(min = 5, max = 150, message = "Do dai ten tu 5 den 150 ki tu")
    private String name;

    @NotBlank(message = "Ten hang khong duoc de trong")
    @Pattern(regexp = "^[^\\s]+(\\s+[^\\s]+)*$", message = "Khong duoc chua khoang trang")
    private String manufacturer;

    @NotNull(message = "Ngay phong khong duoc de trong")
    @PastOrPresent(message = "Thoi diem phong khong duoc la 1 ngay trong tuong lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;

    public Spacecraft() {
    }

    public Spacecraft(String name, String manufacturer, LocalDate date) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.date = date;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public LocalDate getDate() {
        return date;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}