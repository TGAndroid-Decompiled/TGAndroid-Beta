package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class RefererReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        try {
            pk7 u1 = pk7.u1(znc.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                u1.w3 = string;
                u1.a4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
