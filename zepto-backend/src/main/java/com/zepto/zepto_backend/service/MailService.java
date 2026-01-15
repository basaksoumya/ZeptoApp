package com.zepto.zepto_backend.service;

import com.zepto.zepto_backend.enums.UserType;
import com.zepto.zepto_backend.models.User;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Slf4j
@Service
public class MailService {

    // Autowired : We can do autowire in only those classes whoose objects are stored in IOC container.
    // So, What classes objects are stored in IOC container
    // Classes on which we are using annotations like @RestController
    // @Service and @Repository

    // We can't use Autowire because on JavaMailSender class there is no component annotation being used
    // But is there any other way such that springboot will store the object of javamailsendter inside the IOC container.
    // We should create bean of javamailsender

    // JavaMailSender object is getting created inside the AppConfiguration class and from there object is stored in ioc container
    @Autowired
    JavaMailSender javaMailSender;

    @Autowired
    TemplateEngine templateEngine;

    public void sendMailToInviteAdmin(User appAdmin, String inviterName, String role) {
        // We are going to send html template as our mail content
        // Before sending html template directly we need to set values of the variables that are defined inside our html template
        Context context = new Context();
        context.setVariable("recipientName", appAdmin.getUserName());
        context.setVariable("inviterName", inviterName);
        context.setVariable("appName", "Zepto Platform");
        context.setVariable("role", role);
        if(role.equals(UserType.ZEPTO_APP_ADMIN.toString())){
            context.setVariable("acceptUrl", "http://localhost:8085/api/v1/admin/invite/accept/" + appAdmin.getId());
            context.setVariable("rejectUrl", "https://www.google.com/?zx=1758123134340&no_sw_cr=1");
        }else{
            context.setVariable("acceptUrl", "http://localhost:8085/api/v1/warehouse-admin/invite/accept/" + appAdmin.getId());
            context.setVariable("rejectUrl", "https://www.google.com/?zx=1758123134340&no_sw_cr=1");
        }

        String htmlCode = templateEngine.process("invite-app-admin", context);
        // Now we got our content now we need to set this html content as our mail body.
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
        try {
            mimeMessageHelper.setText(htmlCode, true);
            mimeMessageHelper.setTo(appAdmin.getEmail());
            mimeMessageHelper.setSubject("Invitation Email");
            javaMailSender.send(mimeMessage);
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
