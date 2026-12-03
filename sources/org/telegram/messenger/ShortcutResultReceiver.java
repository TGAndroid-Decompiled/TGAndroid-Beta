package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", ygc.t0);
        qic qicVar = (qic) iw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (qicVar != null) {
            pl.e3(new ho0(qicVar, (byte) 13));
        }
    }
}
