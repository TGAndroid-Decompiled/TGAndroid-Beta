package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class RefererReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        try {
            xi7 s1 = xi7.s1(njc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                s1.w3 = string;
                s1.a4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
