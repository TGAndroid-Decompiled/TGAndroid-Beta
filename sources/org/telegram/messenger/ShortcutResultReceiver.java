package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", znc.t0);
        cqc cqcVar = (cqc) uz6.e0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (cqcVar != null) {
            bm.g3(new qo0(cqcVar, (byte) 12));
        }
    }
}
