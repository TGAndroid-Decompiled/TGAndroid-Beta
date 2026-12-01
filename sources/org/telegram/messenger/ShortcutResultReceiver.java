package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", yfc.t0);
        phc phcVar = (phc) nv6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (phcVar != null) {
            gl.d3(new un0(phcVar, (byte) 13));
        }
    }
}
