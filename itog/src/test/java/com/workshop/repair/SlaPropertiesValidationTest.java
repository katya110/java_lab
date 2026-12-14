package com.workshop.repair;

import com.workshop.repair.infrastructure.config.SlaProperties;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

class SlaPropertiesValidationTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(SlaPropertiesTestConfig.class);

    @Test
    void contextStartsWhenUrgentIsStrictlyLessThanNormalAndBothPositive() {
        contextRunner
                .withPropertyValues("repair.sla.normal=48h", "repair.sla.urgent=8h")
                .run(context -> {
                    assertThat(context).hasNotFailed();
                    assertThat(context).hasSingleBean(SlaProperties.class);
                });
    }

    @Test
    void contextFailsStartupWhenUrgentIsGreaterOrEqualToNormal() {
        contextRunner
                .withPropertyValues("repair.sla.normal=8h", "repair.sla.urgent=8h")
                .run(context -> {
                    assertThat(context).hasFailed();
                    assertThat(context.getStartupFailure())
                            .rootCause()
                            .isInstanceOf(IllegalStateException.class)
                            .hasMessageContaining("repair.sla.urgent")
                            .hasMessageContaining("must be strictly less than repair.sla.normal");
                });
    }

    @Test
    void contextFailsStartupWhenDurationIsNegative() {
        contextRunner
                .withPropertyValues("repair.sla.normal=48h", "repair.sla.urgent=-2h")
                .run(context -> {
                    assertThat(context).hasFailed();
                    assertThat(context.getStartupFailure())
                            .hasRootCauseInstanceOf(IllegalStateException.class);
                });
    }

    @Test
    void contextFailsStartupWhenSlaPropertyIsMissing() {
        contextRunner
                .withPropertyValues("repair.sla.normal=48h")
                .run(context -> {
                    assertThat(context).hasFailed();
                    assertThat(context.getStartupFailure())
                            .hasRootCauseInstanceOf(IllegalStateException.class);
                });
    }

    @Configuration
    @EnableConfigurationProperties(SlaProperties.class)
    static class SlaPropertiesTestConfig {
    }
}
