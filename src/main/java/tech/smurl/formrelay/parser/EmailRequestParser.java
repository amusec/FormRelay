package tech.smurl.formrelay.parser;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.util.HtmlUtils;
import tech.smurl.formrelay.dto.SubmissionRequestDto;
import tech.smurl.formrelay.entity.ApiKeyDetails;
import tech.smurl.formrelay.entity.UserEntity;
import tech.smurl.formrelay.repository.UsersRepository;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static org.hibernate.internal.util.PropertiesHelper.map;

@Component
public class EmailRequestParser {

    private final UsersRepository usersRepository;

    public EmailRequestParser(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }


    private String loadTemplate() throws IOException {
        ClassPathResource resource = new ClassPathResource("templates/email/SubmissionForm.html");
        String template;
        var input = resource.getInputStream();
        template = new String(input.readAllBytes(), StandardCharsets.UTF_8);
        return template;
    }

    private String parseBody(Map<String,Object> data, String subject) throws IOException{
        String template = loadTemplate();
        StringBuilder fields = new StringBuilder();
        data.forEach((field,value)->{
            fields.append("""
                    <table width="100%%" cellpadding="0" cellspacing="0"
                           style="font-family:Arial,Helvetica,sans-serif;"><tr>
                            <td style="padding:16px; background-color:#f7f6fc;
                                       border:1px solid #e6e2f2; border-radius:10px;">
                                <p style="margin:0 0 6px; color:#7454d9;
                                          font-size:11px; font-weight:bold;
                                          letter-spacing:1px;">
                                    %s
                                </p>
                                <p style="margin:0; color:#262239;
                                          font-size:16px; line-height:24px;
                                          word-break:break-word;">
                                    %s
                                </p>
                    
                            </td>
                        </tr>
                    
                        <tr>
                            <td height="10" style="font-size:0;">&nbsp;</td>
                        </tr>
                    
                    </table>
                   """.formatted(
                    HtmlUtils.htmlEscape(field.toUpperCase(Locale.ROOT)),
                    HtmlUtils.htmlEscape(value.toString())
            ));
        });

        template = template
                .replace("{{FIELDS}}",fields.toString())
                .replace("{{APP_NAME}}",subject);
        return template;
    }


    public SubmissionRequestDto buildBody(Map<String, Object> data) throws Exception{
        SubmissionRequestDto submissionRequestDto = new SubmissionRequestDto();
        Map<String,String> body= new HashMap<>();
        UserEntity entity;

        if(data.containsKey("api") && !data.get("api").toString().isBlank()){
            entity = usersRepository.findByApiKeys_ApiKeyHash(data.get("api").toString()).orElseThrow(()-> new IllegalArgumentException("Wrong API key provided"));
            submissionRequestDto.setTo(entity.getEmail());
        }else{
            throw new IllegalArgumentException("Key not provided!");
        }

        if(data.containsKey("subject")){
            String subject = data.get("subject").toString();
            submissionRequestDto.setSubject(subject);
            data.remove("subject");

        }else{
            String subject = entity.getApiKeys().stream()
                    .filter(keys-> keys.getApiKeyHash().equals(data.get("api")))
                    .map(ApiKeyDetails::getAppName)
                    .findFirst().orElseThrow();
            submissionRequestDto.setSubject(subject);
        }

        data.remove("api");

        String mailBody = parseBody(data,submissionRequestDto.getSubject());
        submissionRequestDto.setMailBody(mailBody);
        return submissionRequestDto;
    }

}
