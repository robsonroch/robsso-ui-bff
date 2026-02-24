package br.com.robson.robsso_ui_bff.infrastructure.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "app")
public class AppConfigProperties {
    private String key = "robsso-pdv";
    private String version = "1.0.0";
    private String build = "";
    private boolean showUserMenu = true;
    private boolean showNotifications = true;
    private boolean sidebarCollapsedDefault = false;
}
