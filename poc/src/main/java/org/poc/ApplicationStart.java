package org.poc;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Bootstrap;
import io.dropwizard.core.setup.Environment;
import io.dropwizard.jdbi3.JdbiFactory;
import org.jdbi.v3.core.Jdbi;
import org.poc.config.Config;
import org.poc.db.UserDAO;
import org.poc.health.TemplateHealthCheck;
import org.poc.resources.HelloResource;
import org.poc.resources.UserResource;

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
        // H2 database management
        final JdbiFactory jdbiFactory = new JdbiFactory();
        final Jdbi jdbi = jdbiFactory.build(environment, config.getDataSourceFactory(), "h2");
        // DAO management
        final UserDAO userDAO =  jdbi.onDemand(UserDAO.class);
        // resource management
        environment.jersey().register(new UserResource(userDAO));

        HelloResource resource = new HelloResource(config.getTemplate(), config.getDefaultName());
        environment.jersey().register(resource);
        // health management
        TemplateHealthCheck healthCheck = new TemplateHealthCheck(config.getTemplate());
        environment.healthChecks().register("template", healthCheck);
    }
}
