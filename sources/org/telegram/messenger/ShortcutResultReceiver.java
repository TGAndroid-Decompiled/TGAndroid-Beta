package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", glc.t0);
        zmc zmcVar = (zmc) qy6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (zmcVar != null) {
            bm.f3(new so0(zmcVar, (byte) 12));
        }
    }
}
