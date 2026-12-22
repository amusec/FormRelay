package tech.smurl.formrelay.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import tech.smurl.formrelay.dto.EmailResponseDto;
import tech.smurl.formrelay.dto.SubmissionRequestDto;
import tech.smurl.formrelay.parser.EmailRequestParser;
import tech.smurl.formrelay.repository.UsersRepository;

import java.util.Map;

@Service
public class EmailService {

    private final JavaMailSender javaMailSender;
    private final UsersRepository usersRepository;
    private final EmailRequestParser emailRequestParser;

    public EmailService(JavaMailSender javaMailSender, UsersRepository usersRepository, EmailRequestParser emailRequestParser) {
        this.javaMailSender = javaMailSender;
        this.usersRepository = usersRepository;
        this.emailRequestParser = emailRequestParser;
    }





    public EmailResponseDto sendMail(Map<String, Object> data) throws Exception{
        SubmissionRequestDto submissionRequestDto = emailRequestParser.buildBody(data);

        MimeMessage message = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message,"UTF-8");
        helper.setFrom("contact@smurl.tech");
        helper.setTo(submissionRequestDto.getTo());
        helper.setSubject(submissionRequestDto.getSubject());
        helper.setText(String.valueOf(submissionRequestDto.getMailBody()), true);

        javaMailSender.send(message);

        EmailResponseDto responseDto = new EmailResponseDto();
        responseDto.setResponse("Successfull");
        return responseDto;
    }


}
