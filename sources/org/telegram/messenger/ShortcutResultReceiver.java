package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", bgc.t0);
        shc shcVar = (shc) ov6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (shcVar != null) {
            gl.d3(new un0(shcVar, (byte) 13));
        }
    }
}
