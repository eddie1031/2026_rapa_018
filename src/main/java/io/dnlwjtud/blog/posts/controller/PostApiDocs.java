package io.dnlwjtud.blog.posts.controller;

import io.dnlwjtud.blog.posts.dto.EditPostRequest;
import io.dnlwjtud.blog.posts.dto.PostDescription;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.security.Principal;
import java.util.List;

public interface PostApiDocs {

    @Operation(
            summary = "게시글 작성",
            description = "게시글을 작성하기 위한 API입니다.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponse(
            responseCode = "201",
            description = "작성된 게시물에 대한 개략적 정보입니다",
            content = {
                    @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = PostDescription.class
                            )
                    )
            }
    )
    ResponseEntity<PostDescription> savePost(
            @RequestBody EditPostRequest request,
            Principal principal
    );

    @Operation(
            summary = "특정 게시글 조회",
            description = "특정 게시글을 조회하기 위한 API입니다."
    )
    @ApiResponse(
            responseCode = "200",
            description = "특정 번호에 해당하는 게시글 정보를 반환합니다.",
            content = {
                    @Content(
                            mediaType = "application/json",
                            schema = @Schema(
                                    implementation = PostDescription.class
                            )
                    )
            }
    )
    ResponseEntity<PostDescription> findById(@PathVariable Long id);

    @Operation(
            summary = "특정 게시글 조회",
            description = "특정 게시글을 조회하기 위한 API입니다."
    )
    @ApiResponse(
            responseCode = "200",
            description = "작성된 모든 게시물에 대한 목록을 조회하는 API입니다.",
            content = {
                    @Content(
                            mediaType = "application/json",
                            array = @ArraySchema(
                                schema = @Schema(
                                        implementation = PostDescription.class
                                )
                            )
                    )
            }
    )
    ResponseEntity<List<PostDescription>> findAll();

    ResponseEntity<PostDescription> updatePost(
            @RequestBody EditPostRequest request,
            @PathVariable Long id,
            Principal principal
    );

    ResponseEntity<Void> deletePost(
            @PathVariable Long id
    );

}
