package com.cx.workload.controller.base;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.util.List;

@Getter
@Setter
@JsonPropertyOrder({"code", "message", "errorTitle", "data"})
public class PageResponse<T> extends APIResponse<PageResponse.PageData<T>> {

    @Getter
    @Setter
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PageData<T> {
        private List<T> data;
        private long totalElements;
        private int totalPages;
    }

    public PageResponse(List<T> list, long totalElements, int totalPages) {
        super(PageData.<T>builder()
                .data(list)
                .totalElements(totalElements)
                .totalPages(totalPages)
                .build()
        );
    }

    public static <T> PageResponse<T> of(List<T> list, long totalElements, int totalPages) {
        return new PageResponse<>(list, totalElements, totalPages);
    }
}
