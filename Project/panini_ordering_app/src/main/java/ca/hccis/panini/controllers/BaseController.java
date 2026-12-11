package ca.hccis.squash.controllers;

import ca.hccis.squash.util.CisUtility;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Handles the application's general navigation pages.
 */
@Controller
public class BaseController {

    /**
     * Displays the application homepage.
     *
     * @param session the current user session
     * @return the homepage view
     */
    @GetMapping("/")
    public String home(HttpSession session) {
        String currentDate = CisUtility.getCurrentDate("yyyy-MM-dd");
        session.setAttribute("currentDate", currentDate);

        return "index";
    }

    /**
     * Displays the about page.
     *
     * @return the about page view
     */
    @GetMapping("/about")
    public String about() {
        return "other/about";
    }
}