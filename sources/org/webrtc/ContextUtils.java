package org.webrtc;

import android.content.Context;
public class ContextUtils {
    private static final String TAG = "ContextUtils";
    private static Context applicationContext;

    @Deprecated
    public static Context getApplicationContext() {
        return applicationContext;
    }

    public static void initialize(Context context) {
        if (context != null) {
            applicationContext = context;
        } else {
            no5.i("Application context cannot be null for ContextUtils.initialize.");
        }
    }
}
