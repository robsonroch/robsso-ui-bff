package br.com.robson.robsso_ui_bff.domain.model.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageMeta {
    private Integer page;
    private Integer size;
    private Long totalElements;
    private Integer totalPages;
}