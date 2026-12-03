package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", xgc.t0);
        pic picVar = (pic) gw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (picVar != null) {
            ol.d3(new go0(picVar, (byte) 13));
        }
    }
}
