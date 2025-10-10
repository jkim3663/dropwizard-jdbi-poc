package org.poc;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import org.poc.config.Config;
import org.poc.health.TemplateHealthCheck;
import org.poc.resources.HelloResource;

public class ApplicationStart extends Application<Config> {
    public static void main(String[] args) throws Exception {
        new ApplicationStart().run(args);
    }

    @Override
    public void initialize(Bootstrap<Config> bootstrap) {
        super.initialize(bootstrap);
    }

    @Override
    public String getName() {
        return super.getName();
    }

    @Override
    public void run(Config config, Environment environment) throws Exception {
        HelloResource resource = new HelloResource(config.getTemplate(), config.getDefaultName());
        environment.jersey().register(resource);
        TemplateHealthCheck healthCheck = new TemplateHealthCheck(config.getTemplate());
        environment.healthChecks().register("template", healthCheck);
    }
}
