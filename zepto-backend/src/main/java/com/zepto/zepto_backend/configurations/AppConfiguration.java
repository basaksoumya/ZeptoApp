package com.zepto.zepto_backend.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.thymeleaf.TemplateEngine;

import java.util.Properties;


/**
 * As this is the configuration class we should use @Configuration annotation
 * And internally inside this @Configuration annotation we are having @Component annotation
 * So, We will create one configuration for JavaMailSender.
 */
@Configuration
public class AppConfiguration {

    @Bean
    public JavaMailSender createJavaMailSender(){
        JavaMailSenderImpl javaMailSender = new JavaMailSenderImpl();
        javaMailSender.setHost("smtp.gmail.com"); // As our api is going to use gmail's email id thats why we have set host smtp.gmail.com
        javaMailSender.setPort(587); // Our API is going send or recieve email at port number 587
        javaMailSender.setUsername("accioshoppingwebsite@gmail.com");// We will be sending email so, by what email our spring application will send mail to the users
        javaMailSender.setPassword("relcfdwhahhcvokv"); // Password of the email.... It is app password, not actual password
        Properties props = javaMailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true"); // Our springboot api will connect gmail to send email via password so, mail.smtp.auth is true
        props.put("mail.smtp.starttls.enable", "true"); // This property we are setting for secure connection
        return javaMailSender;
    }

    @Bean
    public TemplateEngine createTemplateEngine(){
        return new TemplateEngine();
    }



}
