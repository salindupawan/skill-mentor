package com.stemlink.skillmentor.controllers.v1;

import com.stemlink.skillmentor.controllers.AbstractController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/health")
public class HealthController extends AbstractController {

    @GetMapping
    public ResponseEntity<String> getHealth() {
        return sendOkResponse("health");
    }
}
