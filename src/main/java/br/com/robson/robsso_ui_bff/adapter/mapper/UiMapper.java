package br.com.robson.robsso_ui_bff.adapter.mapper;

import br.com.robson.robsso_ui_bff.domain.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UiMapper {

    br.com.robson.robsso_ui_bff.adapter.rest.dto.BootstrapResponse toDto(BootstrapResponse source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.AppConfig toDto(AppConfig source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.ShellConfig toDto(ShellConfig source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.HeaderConfig toDto(HeaderConfig source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.SidebarConfig toDto(SidebarConfig source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.UserContext toDto(UserContext source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.UserPreferences toDto(UserPreferences source);

    UserPreferences toDomain(br.com.robson.robsso_ui_bff.adapter.rest.dto.UserPreferences source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.ModuleSchema toDto(ModuleSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PageSchema toDto(PageSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.TileSchema toDto(TileSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.DataSourceSchema toDto(DataSourceSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.DataSourceAction toDto(DataSourceAction source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.PermissionsSchema toDto(PermissionsSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.GridSchema toDto(GridSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.SortSchema toDto(SortSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.GridColumnSchema toDto(GridColumnSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.GridActionSchema toDto(GridActionSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.TopBarActionSchema toDto(TopBarActionSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.FormSchema toDto(FormSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.FormDefinition toDto(FormDefinition source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.AfterSaveSchema toDto(AfterSaveSchema source);

    @Mapping(target = "default", source = "defaultValue")
    br.com.robson.robsso_ui_bff.adapter.rest.dto.FormFieldSchema toDto(FormFieldSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.AssignmentSchema toDto(AssignmentSchema source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.AssignmentEndpoint toDto(AssignmentEndpoint source);

    br.com.robson.robsso_ui_bff.adapter.rest.dto.AssignmentMap toDto(AssignmentMap source);
}
