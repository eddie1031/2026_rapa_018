package io.dnlwjtud.blog.posts.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;
import java.time.LocalDateTime;

public record PostDescription(

        @Schema(
            description = "게시물 제목",
            example="너무 멋진 게시글 제목 1"
        )
        String title,

        @Schema(
            description = "게시물 내용",
            example="너무 멋진 게시글 내용 1"
        )
        String content,

        @Schema(
            description = "게시물 작성자",
            example="작성자1"
        )
        String authorName,

        @Schema(
            description = "게시물 작성일",
            example="2026-06-11T05:47:42.770Z"
        )
        LocalDateTime createdAt

) implements Serializable {
}