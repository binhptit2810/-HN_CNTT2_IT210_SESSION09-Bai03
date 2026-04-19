package com.restaurant.session09bai03;

public class FixCode {
}
/*
@Controller
public class ThemeController {
    @PostMapping("/change-theme")
    public String changeTheme(
            @RequestParam("theme") String theme,
            HttpServletResponse response
    ){
        // Validate dữ liệu đầu vào
        if (!theme.equals("light") && !theme.equals("dark")) {
            theme = "light";
        }
        // Tạo cookie
        Cookie cookie = new Cookie("theme", theme);
        // Set thời gian sống 30 ngày
        cookie.setMaxAge(30 * 24 * 60 * 60);
        // Chống XSS
        cookie.setHttpOnly(true);

        // Áp dụng toàn website
        cookie.setPath("/");

        // Nếu có HTTPS thì bật
        // cookie.setSecure(true);

        response.addCookie(cookie);

        return "redirect:/";
    }

    @GetMapping("/")
    public String home(
            @CookieValue(value = "theme", defaultValue = "light") String theme,
            Model model
    ) {
        // Validate lại (phòng cookie bị sửa)
        if (!theme.equals("dark")) {
            theme = "light";
        }
        model.addAttribute("theme", theme);
        return "home";
    }
}
 */