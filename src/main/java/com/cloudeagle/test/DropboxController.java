package com.cloudeagle.test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/dropbox")
public class DropboxController {
    //logger to print the response on console
    private static final Logger log = LoggerFactory.getLogger(DropboxController.class);
    @GetMapping("/team/members")
    public ResponseEntity<String> getMembers() {
        String url = "https://api.dropboxapi.com/2/team/members/list_v2";
        String accessToken = "sl.u.AGFJo_PtXT7mmhmjZdlWAm-hCf8lkKnnqVljTyC-43OLSPmEEhXKBwYD93UC8AhSSubDGW2S2Qpbb6zyteJj00md_MlkQ3iMyO6JT7o7Ybt6QbPSr_5dE-pKL6S07DHfIi0GDhDthxx0JAsUYjYcbVOKNSuweb4xUgLwqYGzk1SdjZbiVcxWHtS2wW8JCHuO0DhodBwCla_1kyXeiD30IQJVW4j5-WpFA0w7mJLDMizk9dhkroh6AKwvweLIMYGTW5rfUdf_pcSOW1gFw314o7gHZ99L_9R8FqVapNGOktyEKe-h9jJhv0yO8mXTHgRWP9KFMlDx2u8EVHF5EAgBhs5Sw4yFzf3C1eHh1GUVOpQkzHEDRtVCgC2tM5p39J94ELnI3tfgsVvSwzMweoNSNrAfgcCEyq_5Ks1qJM_QzryVdfNzKLGmLWURM88oMcQvk_jEgbHu7YiPs_UGgLEEG-BELfEgGvMSGXT8MIZ-3X-QhMSmrq4L1NlWNKCEw0__nNjLOVQODk3Renh2MhUHISivtueb4DL915CIB77uZGpLg-lUjIhALN13XIyHzwQTh5kPuhVO3wqymxN9-OKeIqtn19PDlH9_7x3vbHauXfUDAoOWY6EOi9eFvxdVVC_ZV911frYQO9cREKhdcYtg9Q2Yw9jUqFnjrDyyLCV70QNmBr7S-b-4GzZt7-Acv2TWHzXubwaFqhvXANOx_1wB5xSs6-lzgO3lSaLs21L9hqa2J59hmTWKLDMn6i1pLfsOye1agHOYqyEwyhMb_jUPO1lkTlFNJC69P0d06RWWx39z773rx_Xs0AiQO88xn9lUuTjumSkTVhzph0IqNUsKsSjyZG24aUSDF7C3p6lQRWGXY3-SqvRkwzo-yQzgUiQ-mC-zblmglGJRNrJ_vkI3LaQEgidfBOv-TSyIgomEBzAzZbP7MG_uf8Jk8wYotW-ViYymG0O9POVGBPdkhKGJbYh4uuEnxraDbJfqoxahvlfGW8J7_xAX0lBZb72n81Ih7EdDqTG3gkpTilihRAO7cNoJfZqxWJy_OzspMRK7lJdJbm96HHZbdX3s1RqhJv9b2nWqeZYMuKajWixxtemk3aRnhjNpXd-ktEdWse5MD8vSPji7FLLfxUuiOfbFMmlnDlY"; // Must be a TEAM token

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);
        String requestBody = "{\n" +
                "    \"include_removed\": false,\n" +
                "    \"limit\": 100\n" +
                "}";
        HttpEntity<String> entity = new HttpEntity<>(requestBody, headers);
        try {
            ResponseEntity<String> response =
                    restTemplate.exchange(url, HttpMethod.POST, entity, String.class);
            log.info("Response: "+response);
            return ResponseEntity.ok(response.getBody());
        }  catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}
