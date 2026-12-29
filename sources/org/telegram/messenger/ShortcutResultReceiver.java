package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", t9f.w0);
        ubf ubfVar = (ubf) zz6.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (ubfVar != null) {
            nm.h3(new gp0(ubfVar, (byte) 12));
        }
    }
}
