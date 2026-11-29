package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", aec.t0);
        rfc rfcVar = (rfc) iu6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (rfcVar != null) {
            hm.c3(new jo0(rfcVar, (byte) 13));
        }
    }
}
