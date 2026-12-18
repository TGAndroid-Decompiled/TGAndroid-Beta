package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ztc.w0);
        yvc yvcVar = (yvc) l47.d0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (yvcVar != null) {
            cm.f3(new ip0(yvcVar, (byte) 12));
        }
    }
}
