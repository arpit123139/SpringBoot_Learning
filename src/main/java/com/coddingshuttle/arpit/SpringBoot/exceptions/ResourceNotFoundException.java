package com.coddingshuttle.arpit.SpringBoot.exceptions;

import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.RequestBody;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String msg)
    {
        super(msg);
    }
}
