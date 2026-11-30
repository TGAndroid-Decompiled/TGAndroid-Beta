package org.telegram.messenger;

import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.HashMap;
public class GcmPushListenerService extends FirebaseMessagingService {
    public static final int n = 0;

    @Override
    public final void c(ld9 ld9Var) {
        long parseLong;
        Bundle bundle = ld9Var.a;
        String string = bundle.getString("from");
        if (ld9Var.b == null) {
            ?? npaVar = new npa(0);
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        npaVar.put(str, str2);
                    }
                }
            }
            ld9Var.b = npaVar;
        }
        HashMap hashMap = new HashMap(ld9Var.b);
        Object obj2 = bundle.get("google.sent_time");
        if (obj2 instanceof Long) {
            parseLong = ((Long) obj2).longValue();
        } else {
            if (obj2 instanceof String) {
                try {
                    parseLong = Long.parseLong((String) obj2);
                } catch (NumberFormatException unused) {
                    Log.w("FirebaseMessaging", "Invalid sent time: " + obj2);
                }
            }
            parseLong = 0;
        }
        if (g11.a) {
            ed4.b("FCM received data: " + hashMap + " from: " + string);
        }
        PushListenerController.processRemoteMessage(2, (String) hashMap.get("p"), parseLong);
    }

    @Override
    public final void d(String str) {
        hl.d3(new bv2(str, (byte) 5));
    }
}
