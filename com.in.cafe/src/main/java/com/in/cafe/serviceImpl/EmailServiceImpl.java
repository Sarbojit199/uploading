package com.in.cafe.serviceImpl;

import com.in.cafe.exception.EmailNotVerifiedException;
import com.in.cafe.service.EmailService;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

                  /*  It is used to mark a class as a service provider.
It is applied only to classes.
It is part of the stereotype annotations in Spring (along with @Controller, @Repository, and @Component).
Spring context will autodetect these classes when annotation-based configuration and classpath scanning are used. */

@Slf4j
@Service
public class EmailServiceImpl implements EmailService {




    private static final Logger logger = LoggerFactory.getLogger(EmailServiceImpl.class);



    @Autowired
    private JavaMailSender mailSender;


    @Value("${app.frontend.url:http://localhost:4200}")
    private String frontendUrl;


    @Value("${spring.mail.username}")
    private String fromEmail;


    @Override
    public void sendVerificationEmail(String toEmail, String token) {
        try{
            SimpleMailMessage message= new SimpleMailMessage();
          //  logger.info(" We are inside send verification email {}",toEmail,fromEmail, frontendUrl);

            message.setFrom("punorj11aug1999@gmail.com");
            message.setTo(toEmail);
            message.setSubject("Netflix Clone = Verify Your Email");

            String verificationLink = frontendUrl + "/verify-email?token="  +token;

            String emailBody= "Welcome to NetflixClone!\n\n"
                    +"Thank you for registering. " +verificationLink+ "\n\n" + "This link expire in 24 hours";

            message.setText(emailBody);
            mailSender.send(message);
            logger.info("Verification email is sent to {}",toEmail);


        }catch(Exception ex){
            logger.error("Failed to send verification email to {}: {}", toEmail, ex.getMessage(),ex);
            throw new EmailNotVerifiedException("Failed to send verification email");
        }


    }

    @Override
    public void sendPasswordResetEmail(String toEmail, String token) {
        try{

            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(toEmail);

            message.setSubject("Netflix Clone : Reset Password");

            String resetLink = frontendUrl + "/verify-email?token="  +token;

            String emailBody= "Welcome to NetflixClone!\n\n"
                    +"Thank you for regisering. " +resetLink+ "\n\n" + "This link expire in 24 hours";

            message.setText(emailBody);

            mailSender.send(message);

            logger.info("Password reset email sent to {}", toEmail);

        }catch(Exception ex){
            logger.error("Failed to send password reset email to {}: {}", toEmail, ex.getMessage(), ex);
            throw new RuntimeException("Failed to send password reset email");

        }


    }
}
