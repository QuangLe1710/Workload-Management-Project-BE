package com.cx.workload.controller.base;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;

@Component
public class Header implements ResponseHeader {

    @Override
    public HttpHeaders getHeader() {
        return buildHeaderCommon();
    }

    private HttpHeaders buildHeaderCommon() {
        HttpHeaders header = new HttpHeaders();
        header.add("Expires", "Mon, 26 Jul 1997 05:00:00 GMT");
        header.add("Cache-Control", "no-store, no-cache, must-revalidate, proxy-revalidate");
        header.add("Content-Type", "application/json; charset=utf-8");
        header.add("X-Content-Type-Options", "nosniff");
        header.add("X-Robots-Tag", "noindex, nofollow");
        header.add("X-XSS-Protection", "1; mode=block");
        header.add("X-Frame-Options", "DENY");
        return header;
    }
}
