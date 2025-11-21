package com.smartlogistics;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("webapi")
public class AppConfig extends Application {
    // No constructor needed, Jersey auto-scans @Path and @Provider classes
}

