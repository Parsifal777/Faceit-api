package com.faceit.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping(PageApi.BASE_URL)
public interface PageApi {

    String BASE_URL = "/";

    @GetMapping
    String index();
}