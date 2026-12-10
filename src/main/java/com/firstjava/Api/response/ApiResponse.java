package com.firstjava.Api.response;

import org.springframework.data.domain.Page;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)   // masque les champs null (page, limit…)
public record ApiResponse<T>(
        boolean success,
        String message,
        T data,
        Integer page,
        Integer limit,
        Long total,
        Integer totalPages
) {

    // Réponse réussie simple
    public static <T> ApiResponse<T> ok(T data, String message) {
        return new ApiResponse<>(true, message, data, null, null, null, null);
    }

    // Réponse réussie avec pagination
    public static <T> ApiResponse<java.util.List<T>> paginated(Page<T> page, String message) {
        return new ApiResponse<>(
                true,
                message,
                page.getContent(),
                page.getNumber() + 1,          // page 1, 2, 3… (Spring commence à 0)
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages()
        );
    }

    // Réponse d'erreur
    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null, null, null, null, null);
    }
}
