package nl.novi.bac26gereedschapwebapi.controllers;

import nl.novi.bac26gereedschapwebapi.helpers.UrlHelper;
import nl.novi.bac26gereedschapwebapi.services.ToolService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tools")
public class ToolController {

    private final ToolService toolService;
    private final UrlHelper urlHelper;

    public ToolController(ToolService toolService, UrlHelper urlHelper) {
        this.toolService = toolService;
        this.urlHelper = urlHelper;
    }
}
