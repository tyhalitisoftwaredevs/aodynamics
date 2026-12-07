package com.aodynamics.site;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WebsiteController {
    private final InquiryRepository inquiries;

    @Value("${aodynamics.contact-email:}")
    private String contactEmail;

    @Value("${aodynamics.phone:}")
    private String phone;

    @Value("${aodynamics.address:}")
    private String address;

    public WebsiteController(InquiryRepository inquiries) {
        this.inquiries = inquiries;
    }

    @ModelAttribute
    public void addBusinessDetails(Model model) {
        model.addAttribute("contactEmail", contactEmail);
        model.addAttribute("phone", phone);
        model.addAttribute("address", address);
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/services")
    public String services() {
        return "services";
    }

    @GetMapping("/gallery")
    public String gallery() {
        return "gallery";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("form", new InquiryForm());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(
            @Valid @ModelAttribute("form") InquiryForm form,
            BindingResult bindingResult) {
        if (form.getWebsite() != null && !form.getWebsite().isBlank()) {
            bindingResult.reject("inquiry.spam", "We could not submit this inquiry. Please try again.");
        }
        if (bindingResult.hasErrors()) {
            return "contact";
        }

        inquiries.save(new Inquiry(
                form.getName().trim(),
                form.getEmail().trim(),
                form.getService(),
                form.getMessage().trim()));
        return "redirect:/contact/received";
    }

    @GetMapping("/contact/received")
    public String received() {
        return "received";
    }
}
