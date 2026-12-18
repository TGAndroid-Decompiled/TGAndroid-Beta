package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class RefererReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        try {
            ep7 s1 = ep7.s1(ztc.w0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                s1.z3 = string;
                s1.d4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
