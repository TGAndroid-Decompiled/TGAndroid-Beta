package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", uic.t0);
        mkc mkcVar = (mkc) yw6.d0(intExtra).p1.remove(intent.getStringExtra("req_id"));
        if (mkcVar != null) {
            ul.e3(new mo0(mkcVar, (byte) 13));
        }
    }
}
