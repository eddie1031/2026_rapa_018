package io.dnlwjtud.blog.posts.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.LocalDateTime;

public record PostDescription(

        String title,

        String content,

        String authorName,

        LocalDateTime createdAt
) implements Serializable {
}