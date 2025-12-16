package com.movicoders.signings

import com.movicoders.commons.config.management.ApplicationConfiguration
import com.movicoders.commons.config.persistence.DatasourceConfiguration
import com.movicoders.commons.config.persistence.HibernateConfiguration
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.ComponentScan
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Import
import org.springframework.orm.jpa.JpaVendorAdapter
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter
import org.springframework.transaction.annotation.EnableTransactionManagement

@Configuration
@EntityScan(basePackages = ["com.movicoders.signings"])
@EnableTransactionManagement
@ComponentScan(basePackages = ["com.movicoders.signings", "com.movicoders.commons"])
@Import(HibernateConfiguration::class, DatasourceConfiguration::class)
@EnableConfigurationProperties(ApplicationConfiguration::class)
open class SigningsTestConfiguration {
    @Bean
    open fun jpaVendorAdapter(): JpaVendorAdapter = HibernateJpaVendorAdapter()

}