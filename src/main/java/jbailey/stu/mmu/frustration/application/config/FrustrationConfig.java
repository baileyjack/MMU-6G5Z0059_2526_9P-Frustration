package jbailey.stu.mmu.frustration.application.config;

import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "frustration")
public class FrustrationConfig {
    private Map<String, ScenarioConfig> scenarios;

    public Map<String, ScenarioConfig> getScenarios() { return scenarios; }
    public void setScenarios(Map<String, ScenarioConfig> scenarios) { this.scenarios = scenarios; }
}
