package br.com.robson.robsso_ui_bff.infrastructure.mongo;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "ui_schemas")
public class UiSchemaDocument {
    @Id
    private String id;
    private String moduleKey;
    private String version;
    private Object schema;
}
