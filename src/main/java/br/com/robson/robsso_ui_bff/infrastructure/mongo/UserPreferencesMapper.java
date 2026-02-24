package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import br.com.robson.robsso_ui_bff.domain.model.UserPreferences;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserPreferencesMapper {
    UserPreferences toDomain(UserPreferencesDocument document);
    UserPreferencesDocument toDocument(UserPreferences domain);
    void updateDocument(UserPreferences domain, @MappingTarget UserPreferencesDocument document);
}
