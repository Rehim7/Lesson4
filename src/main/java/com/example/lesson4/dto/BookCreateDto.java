package com.example.lesson4.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BookCreateDto {
    @NotBlank
    @Size(min = 1, max = 100)
    private String title;

    @NotBlank
    @Size(min = 1, max = 100)
    private String author;

    @NotBlank
    @Size(min = 1, max = 100)
    private String isbn;

    @NotBlank
    @Min(value = 1450, message = "Published year must be after 1450")
    private int publishedYear;





}
