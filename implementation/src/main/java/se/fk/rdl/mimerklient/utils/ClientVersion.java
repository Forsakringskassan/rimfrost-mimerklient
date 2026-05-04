package se.fk.rdl.mimerklient.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ClientVersion {

    private ClientVersion() {}

    public static String get() {
        return get(ClientVersion.class.getClassLoader());
    }

    static String get(ClassLoader classLoader) {
        Properties props = new Properties();

        try (InputStream in = classLoader.getResourceAsStream("application.properties")) {
            if (in == null) {
                return "unknown";
            }

            props.load(in);
            return props.getProperty("client.version", "unknown");
        }
        catch (IOException e) {
            throw new IllegalStateException("Could not read client version", e);
        }
    }
}