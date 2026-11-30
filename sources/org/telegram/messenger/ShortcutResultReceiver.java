package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", pdc.t0);
        gfc gfcVar = (gfc) ot6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (gfcVar != null) {
            gl.d3(new jn0(gfcVar, (byte) 13));
        }
    }
}
