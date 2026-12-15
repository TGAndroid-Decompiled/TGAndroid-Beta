package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
public class CallReceiver extends BroadcastReceiver {
    public static final int a = 0;

    public static void a() {
        String str = null;
        String string = joa.q().getString("last_call_phone_number", null);
        if (string != null && System.currentTimeMillis() - joa.q().getLong("last_call_time", 0L) < 54000000) {
            str = string;
        }
        if (str != null) {
            uv7.e().k(uv7.m4, str);
        }
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.PHONE_STATE") && TelephonyManager.EXTRA_STATE_RINGING.equals(intent.getStringExtra("state"))) {
            String i = yf8.i(intent.getStringExtra("incoming_number"), false);
            joa.q().edit().putString("last_call_phone_number", i).putLong("last_call_time", System.currentTimeMillis()).apply();
            uv7.e().k(uv7.m4, i);
        }
    }
}
