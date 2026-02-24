package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "ui_user_preferences")
public class UserPreferencesDocument {
    @Id
    private String id;
    private String theme;
    private String density;
    private String language;
    private String homeModule;
    private List<String> favorites;
}
