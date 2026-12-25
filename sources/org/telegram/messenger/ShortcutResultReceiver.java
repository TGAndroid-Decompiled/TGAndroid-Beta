package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", yuc.w0);
        cxc cxcVar = (cxc) i57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (cxcVar != null) {
            cn.g3(new hq0(cxcVar, (byte) 12));
        }
    }
}
