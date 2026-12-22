package tech.smurl.formrelay.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.smurl.formrelay.dto.EmailResponseDto;
import tech.smurl.formrelay.service.EmailService;

import java.util.Map;

@RestController
@RequestMapping("/submit")
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService){
        this.emailService = emailService;
    }



    @RequestMapping
    public ResponseEntity<EmailResponseDto> sendMail(@RequestParam Map<String, Object> data) throws Exception{
        EmailResponseDto emailResponseDto = emailService.sendMail(data);
        return ResponseEntity.ok(emailResponseDto);
    }
}
