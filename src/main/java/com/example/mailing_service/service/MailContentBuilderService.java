package com.example.mailing_service.service;

import com.example.mailing_service.entity.Content;
import org.springframework.stereotype.Service;


//HTML 생성.
@Service
public class MailContentBuilderService {

    private static final String BASE_URL = "http://localhost:8080";


    public String buildHtml(Content content){
        String title  = escapeHtml(content.getTitle());
        String bodyPreview = createPreview(content.getBody(), 120);
        String escapedPreview = escapeHtml(bodyPreview);
        String contentUrl = BASE_URL + "/contents/" + content.getId();

        String imageSection = "";
        if(content.getImageUrl() != null && !content.getImageUrl().isBlank()){
            imageSection = """
                    <div style="margin: 20px 0;">
                        <img src="%s" alt="content image" style="max-width: 100%%; height:auto; border-radius: 8px;" />
                        </div>
                    """.formatted(escapeHtml(content.getImageUrl()));
        }

        return """
                <html>
                <body style="margin:0; padding:0; background-color:#f7f7f7; font-family:Arial, sans-serif;">
                    <div style="max-width:600px; margin:40px auto; background-color:#ffffff; padding:32px; border-radius:12px;">
                        <h1 style="font-size:28px; margin-bottom:16px; color:#222222;">%s</h1>

                        %s

                        <p style="font-size:16px; line-height:1.6; color:#444444;">
                            %s
                        </p>

                        <div style="margin-top:32px; text-align:center;">
                            <a href="%s"
                               style="display:inline-block; padding:14px 24px; background-color:#2d6cdf; color:#ffffff; text-decoration:none; border-radius:8px; font-weight:bold;">
                                전체 내용 보기
                            </a>
                        </div>

                        <p style="margin-top:24px; font-size:13px; color:#888888; word-break:break-all;">
                            버튼이 동작하지 않으면 아래 링크를 이용해 주세요.<br/>
                            %s
                        </p>
                    </div>
                </body>
                </html>
                """.formatted(title, imageSection, escapedPreview, contentUrl, escapeHtml(contentUrl));

    }

    private String createPreview(String body, int maxLength){
        if(body == null){
            return "";
        }
        String normalized = body.replace("\n", " ").trim();

        if(normalized.length() <= maxLength){
            return normalized;
        }

        return normalized.substring(0, maxLength) + "...";
    }

    private String escapeHtml(String value){
        if (value == null){
            return "";
        }

        return value.replace("&", "&amp;")
        .replace("<","&lt;")
        .replace(">","&gt;")
        .replace("\"", "&quot;")
        .replace("`", "&#39;");
    }

}