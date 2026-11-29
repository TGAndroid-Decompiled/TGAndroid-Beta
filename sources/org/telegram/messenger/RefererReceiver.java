package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class RefererReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        try {
            ye7 t1 = ye7.t1(aec.t0);
            String string = intent.getExtras().getString("referrer");
            if (string != null) {
                t1.u3 = string;
                t1.Y3.edit().putString("installReferer", string).commit();
            }
        } catch (Exception unused) {
        }
    }
}
