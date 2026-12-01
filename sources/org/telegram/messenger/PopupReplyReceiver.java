package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", dgc.t0);
            if (!dgc.q(intExtra)) {
                return;
            }
            pt7.l0.c(new ct7(pt7.n(intExtra), (byte) 0));
        }
    }
}
