package com.rgb.securitytest2.controller;

import com.rgb.securitytest2.service.SomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HomeController {
    private final SomeService someService;

    @GetMapping("/hello")
    public String hello() {
        return "Salam Dünya!";
    }

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Bu endpoint hamıya açıqdır";
    }

    @GetMapping("/user/dashboard")
    @PreAuthorize("hasRole('USER')")
    public String userDashboard() {
        return "Salam User! Bu səhifəni yalnız USER görə bilər";
    }

    @GetMapping("/admin/panel")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminPanel() {
        return "Salam Admin! Bu səhifəni yalnız ADMIN görə bilər";
    }

    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public String me(@AuthenticationPrincipal UserDetails userDetails) {
        return "İstifadəçi adın: " + userDetails.getUsername() +
                " | Rolların: " + userDetails.getAuthorities() +
                " | Aktifdir: " + userDetails.isEnabled();
    }

    @GetMapping("/me-2")
    public String hello(Authentication authentication) {
        return authentication.getName() + " -------- " +           // istifadəçi adı
                authentication.getAuthorities() + " -------- " +   // rollar
                authentication.getPrincipal() + " -------- " +     // UserDetails obyekti
                authentication.isAuthenticated();                  // login olub?
    }

    @GetMapping("/me-3")
    public String sayHello() {
        return someService.getCurrentUser();
    }

    // @PreAuthorize("hasRole('ADMIN') or #username == authentication.name")
    // Admin bütün istifadəçiləri görə bilər. User isə yanlız özünü

    // @PostAuthorize("returnObject.body.data.username == authentication.name or hasRole('ADMIN')")
    // Əccəlcə işləyir sonra yoxlayır

}
