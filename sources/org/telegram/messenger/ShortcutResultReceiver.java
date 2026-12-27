package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", mfe.w0);
        qhe qheVar = (qhe) q57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (qheVar != null) {
            an.h3(new eq0(qheVar, (byte) 12));
        }
    }
}
