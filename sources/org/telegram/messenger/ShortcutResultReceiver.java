package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ygc.t0);
        qic qicVar = (qic) hw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (qicVar != null) {
            ol.d3(new go0(qicVar, (byte) 13));
        }
    }
}
