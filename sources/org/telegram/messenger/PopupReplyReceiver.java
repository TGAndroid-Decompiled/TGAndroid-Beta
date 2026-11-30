package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", pdc.t0);
            if (!pdc.q(intExtra)) {
                return;
            }
            dr7.l0.c(new qq7(dr7.n(intExtra), (byte) 0));
        }
    }
}
