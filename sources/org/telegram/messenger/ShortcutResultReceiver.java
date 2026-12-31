package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", zhf.w0);
        yjf yjfVar = (yjf) cw6.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (yjfVar != null) {
            pm.h3(new ap0(yjfVar, (byte) 12));
        }
    }
}
