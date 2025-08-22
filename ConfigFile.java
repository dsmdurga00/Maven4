package com.durga.resource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

@Configuration
public class ConfigFile {

	@Bean
	public DriverManagerDataSource mydata() {
		
		DriverManagerDataSource dataS = new DriverManagerDataSource();
		
		dataS.setDriverClassName("com.mysql.cj.jdbc.Driver");
		dataS.setUrl("jdbc:mysql://localhost:3306/springdata");
		dataS.setUsername("root");
		dataS.setPassword("Pass@123");
		
		return dataS;
	}
	
	@Bean
	public JdbcTemplate myjdbc() {
		
		JdbcTemplate mytemp = new JdbcTemplate();
		
		mytemp.setDataSource(mydata());
		
		return mytemp;
	}
}
