package io.dnlwjtud.blog.posts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record EditPostRequest(

        @NotBlank
        @Length(min = 10, max = 100)
        String title,

        @NotBlank
        @Length(min = 1, max = 250)
        String content
) {
}
