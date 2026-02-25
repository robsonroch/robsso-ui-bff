package br.com.robson.robsso_ui_bff.domain.model.admin;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PaginatedRolesResponse {
    private List<RoleResponse> items;
    private PageMeta page;
}