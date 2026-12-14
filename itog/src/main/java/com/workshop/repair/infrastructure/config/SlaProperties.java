package com.workshop.repair.infrastructure.config;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "repair.sla")
public class SlaProperties implements InitializingBean {

    private Duration normal;
    private Duration urgent;

    public Duration getNormal() {
        return normal;
    }

    public void setNormal(Duration normal) {
        this.normal = normal;
    }

    public Duration getUrgent() {
        return urgent;
    }

    public void setUrgent(Duration urgent) {
        this.urgent = urgent;
    }

    @Override
    public void afterPropertiesSet() {
        if (normal == null || urgent == null) {
            throw new IllegalStateException("Both repair.sla.normal and repair.sla.urgent must be configured");
        }
        if (normal.isZero() || normal.isNegative()) {
            throw new IllegalStateException("repair.sla.normal must be strictly positive, got: " + normal);
        }
        if (urgent.isZero() || urgent.isNegative()) {
            throw new IllegalStateException("repair.sla.urgent must be strictly positive, got: " + urgent);
        }
        if (urgent.compareTo(normal) >= 0) {
            throw new IllegalStateException(
                    "repair.sla.urgent (" + urgent + ") must be strictly less than repair.sla.normal (" + normal + ")"
            );
        }
    }
}
