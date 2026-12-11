package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", djc.t0);
        xkc xkcVar = (xkc) rx6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (xkcVar != null) {
            am.f3(new so0(xkcVar, (byte) 12));
        }
    }
}
