package com.aodynamics.site;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(WebsiteController.class)
class WebsiteControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private InquiryRepository inquiries;

    @Test
    void galleryPageShowsStoreCategories() throws Exception {
        mockMvc.perform(get("/gallery"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Joysticks &amp; controllers")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString("Chargers &amp; adapters")));
    }

    @Test
    void contactPageShowsConfiguredBusinessEmailAndCallablePhone() throws Exception {
        mockMvc.perform(get("/contact"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString(
                        "mailto:asenathoziel@gmail.com")))
                .andExpect(content().string(org.hamcrest.Matchers.containsString(
                        "tel:0835384231")));
    }

    @Test
    void validInquiryIsSavedAndRedirected() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "Taylor")
                        .param("email", "taylor@example.com")
                        .param("service", "Website or app development")
                        .param("message", "I need a portfolio website.")
                        .param("website", ""))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contact/received"));

        verify(inquiries).save(any(Inquiry.class));
    }

    @Test
    void invalidEmailIsRejectedWithoutSaving() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "Taylor")
                        .param("email", "not-an-email")
                        .param("service", "Other")
                        .param("message", "I need some help.")
                        .param("website", ""))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString(
                        "Enter a valid email address.")));

        verifyNoInteractions(inquiries);
    }

    @Test
    void honeypotSubmissionIsRejectedWithoutSaving() throws Exception {
        mockMvc.perform(post("/contact")
                        .param("name", "Taylor")
                        .param("email", "taylor@example.com")
                        .param("service", "Other")
                        .param("message", "I need some help.")
                        .param("website", "https://spam.example"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString(
                        "We could not submit this inquiry.")));

        verifyNoInteractions(inquiries);
    }
}
