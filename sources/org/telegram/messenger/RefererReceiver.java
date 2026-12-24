package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class RefererReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        try {
            pq7 v1 = pq7.v1(hwc.w0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                v1.z3 = string;
                v1.d4.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
