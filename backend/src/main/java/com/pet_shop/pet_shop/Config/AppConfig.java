package com.pet_shop.pet_shop.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

import com.pet_shop.pet_shop.App.Gateway.Cliente.FinderClienteResumo;
import com.pet_shop.pet_shop.App.Gateway.Cliente.FinderClienteResumoByCpf;
import com.pet_shop.pet_shop.App.UseCase.Cliente.CreateClienteUseCase;
import com.pet_shop.pet_shop.App.UseCase.Cliente.FinderClienteResumoByCpfUseCase;
import com.pet_shop.pet_shop.App.UseCase.Cliente.FinderClienteResumoUseCase;
import com.pet_shop.pet_shop.Domain.Repositories.ClienteSaver;
import com.pet_shop.pet_shop.Infra.Persistence.Repositories.ClienteSaverMysql;
import com.pet_shop.pet_shop.Infra.Persistence.Repositories.FinderClienteResumoByCpfMysql;
import com.pet_shop.pet_shop.Infra.Persistence.Repositories.FinderClienteResumoMysql;

@Configuration
public class AppConfig {

    @Bean
    public ClienteSaver clienteSaver(JdbcTemplate jdbcTemplate) {
        return new ClienteSaverMysql(jdbcTemplate);
    }

    @Bean
    public CreateClienteUseCase createClienteUseCase(ClienteSaver clienteSaver) {
        return new CreateClienteUseCase(clienteSaver);
    }

    @Bean
    public FinderClienteResumo finderClienteResumo(JdbcTemplate jdbcTemplate) {
        return new FinderClienteResumoMysql(jdbcTemplate);
    }

    @Bean
    public FinderClienteResumoUseCase finderClienteResumoUseCase(FinderClienteResumo finderClienteResumo) {
        return new FinderClienteResumoUseCase(finderClienteResumo);
    }

    @Bean
    public FinderClienteResumoByCpf finderClienteResumoByCpf(JdbcTemplate jdbcTemplate) {
        return new FinderClienteResumoByCpfMysql(jdbcTemplate);
    }

    @Bean
    public FinderClienteResumoByCpfUseCase finderClienteByCpfUseCase(
            FinderClienteResumoByCpf finderClienteResumoByCpf) {
        return new FinderClienteResumoByCpfUseCase(finderClienteResumoByCpf);
    }
}
