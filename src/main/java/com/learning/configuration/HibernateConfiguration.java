package com.learning.configuration;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;

public class HibernateConfiguration {

	public static SessionFactory getSessionFactory() {
		
		Properties hibernateProperties =new Properties();
		
		hibernateProperties.put(Environment.DIALECT,"org.hibernate.dialect.MySQLDialect");
		hibernateProperties.put(Environment.JAKARTA_JDBC_URL,"jdbc:mysql://localhost:3306/myproject");
		hibernateProperties.put(Environment.JAKARTA_JDBC_USER,"root");
		hibernateProperties.put(Environment.JAKARTA_JDBC_PASSWORD,"root");
		hibernateProperties.put(Environment.HBM2DDL_AUTO,"create");
		hibernateProperties.put(Environment.SHOW_SQL,"true");
		hibernateProperties.put(Environment.FORMAT_SQL,"true");

		
		StandardServiceRegistry ssr= new StandardServiceRegistryBuilder().applySettings(hibernateProperties).build();
		
		Metadata metadata = new MetadataSources(ssr).addAnnotatedClasses(com.learning.entity.Student.class,com.learning.entity.Address.class).getMetadataBuilder().build();
		
		
		return metadata.buildSessionFactory();
	}

}
