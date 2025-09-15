package com.aibriq.edu.backend.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * MVC controller that handles basic cases
 * (redirecting to the root page, and error handling)
 * @author Igor Zuykov
 */
@Controller
public class MvcBaseController implements ErrorController {

    /**
     * Mapping to the root page with SPA
     *
     * @return page name
     */
    @RequestMapping(value = "/")
    public String index() {
        return "forward:/index.html";
    }

}
