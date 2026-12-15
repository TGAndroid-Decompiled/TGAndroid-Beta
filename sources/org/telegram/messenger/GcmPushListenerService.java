package org.telegram.messenger;

import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.util.HashMap;
public class GcmPushListenerService extends FirebaseMessagingService {
    public static final int n = 0;

    @Override
    public final void c(si9 si9Var) {
        long parseLong;
        Bundle bundle = si9Var.a;
        String string = bundle.getString("from");
        if (si9Var.b == null) {
            ?? ivaVar = new iva(0);
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        ivaVar.put(str, str2);
                    }
                }
            }
            si9Var.b = ivaVar;
        }
        HashMap hashMap = new HashMap(si9Var.b);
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
        if (o21.a) {
            zf4.b("FCM received data: " + hashMap + " from: " + string);
        }
        PushListenerController.processRemoteMessage(2, (String) hashMap.get("p"), parseLong);
    }

    @Override
    public final void d(String str) {
        bm.f3(new ix2(str, (byte) 5));
    }
}
