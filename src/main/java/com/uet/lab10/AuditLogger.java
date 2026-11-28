
package com.uet.lab10;

public class AuditLogger {

    // volatile makes the instance visible correctly to other threads
    private static volatile AuditLogger instance;

    // Private constructor
    private AuditLogger() {
        System.out.println("AuditLogger constructor executed.");
    }

    // Thread-safe Singleton using Double-Checked Locking
    public static AuditLogger getInstance() {

        // First check
        if (instance == null) {

            // Lock the class during initialization
            synchronized (AuditLogger.class) {

                // Second check
                if (instance == null) {
                    instance = new AuditLogger();
                }
            }
        }

        return instance;
    }
}
