package sn.isi.l3gl.core.config;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@AutoConfiguration
@ComponentScan(basePackages = "sn.isi.l3gl.core")
@EntityScan(basePackages = "sn.isi.l3gl.core.model")
@EnableJpaRepositories(basePackages = "sn.isi.l3gl.core.repository")
public class TaskCoreAutoConfiguration {
}
