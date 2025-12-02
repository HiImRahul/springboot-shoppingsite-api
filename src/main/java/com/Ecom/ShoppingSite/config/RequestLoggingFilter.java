package com.Ecom.ShoppingSite.config;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Enumeration;
import java.util.List;

@Component
public class RequestLoggingFilter implements Filter {

    private static final Logger logger = LoggerFactory.getLogger("REQUEST_LOGGER");

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, jakarta.servlet.ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        StringBuilder sb = new StringBuilder();
        sb.append("\n=== Incoming Request ===\n");
        sb.append("Method: ").append(req.getMethod()).append("\n");
        sb.append("URI: ").append(req.getRequestURI()).append("\n");
        sb.append("Content-Type: ").append(req.getContentType()).append("\n");

        // Headers
        sb.append("Headers:\n");
        Enumeration<String> headerNames = req.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String name = headerNames.nextElement();
            sb.append("\t").append(name).append(": ").append(req.getHeader(name)).append("\n");
        }

        // Parameters
        sb.append("Parameters:\n");
        req.getParameterMap().forEach((k, v) -> sb.append("\t").append(k).append(": ").append(String.join(",", v)).append("\n"));

        // Log uploaded files (if multipart)
        if (req instanceof MultipartHttpServletRequest) {
            MultipartHttpServletRequest multiReq = (MultipartHttpServletRequest) req;
            sb.append("Uploaded Files:\n");
            for (List<MultipartFile> fileList : multiReq.getMultiFileMap().values()) {
                for (MultipartFile file : fileList) {
                    sb.append("\t").append(file.getOriginalFilename())
                            .append(" [size=").append(file.getSize()).append(" bytes]\n");
                }
            }
        }

        sb.append("========================\n");

        logger.info(sb.toString());

        chain.doFilter(request, response);
    }
}
