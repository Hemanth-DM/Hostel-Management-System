package com.hostel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Gives every screen its own browser URL. All of these paths serve the same
 * single-page app (index.html); the JavaScript router then shows the right page,
 * so refreshing or bookmarking any URL works.
 */
@Controller
public class PageController {

    @GetMapping({
            "/",
            "/dashboard",
            "/add-student",
            "/view-students",
            "/reports",
            "/reports/pending-fees",
            "/reports/room",
            "/reports/admissions"
    })
    public String page() {
        return "forward:/index.html";
    }
}
