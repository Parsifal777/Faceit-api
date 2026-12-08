package com.faceit.controller;

import com.faceit.api.PageApi;
import org.springframework.stereotype.Controller;
@Controller
public class PageController implements PageApi {

    @Override
    public String index() {
        return "index";
    }
}
