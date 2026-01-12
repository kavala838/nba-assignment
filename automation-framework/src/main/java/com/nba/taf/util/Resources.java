package com.nba.taf.util;

import java.io.InputStream;

public final class Resources {
    private Resources() {}

    public static byte[] readClasspathBytes(String resource) throws Exception {
        try (InputStream in = Resources.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) throw new IllegalArgumentException("Resource not found: " + resource);
            return in.readAllBytes();
        }
    }

    public static boolean exists(String resource) {
        return Resources.class.getClassLoader().getResource(resource) != null;
    }
}
