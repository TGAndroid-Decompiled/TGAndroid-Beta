package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
public class CallReceiver extends BroadcastReceiver {
    public static final int a = 0;

    public static void a() {
        String str = null;
        String string = wja.q().getString("last_call_phone_number", null);
        if (string != null && System.currentTimeMillis() - wja.q().getLong("last_call_time", 0L) < 54000000) {
            str = string;
        }
        if (str != null) {
            or7.e().k(or7.k4, str);
        }
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.PHONE_STATE") && TelephonyManager.EXTRA_STATE_RINGING.equals(intent.getStringExtra("state"))) {
            String h = pb8.h(intent.getStringExtra("incoming_number"), false);
            wja.q().edit().putString("last_call_phone_number", h).putLong("last_call_time", System.currentTimeMillis()).apply();
            or7.e().k(or7.k4, h);
        }
    }
}
