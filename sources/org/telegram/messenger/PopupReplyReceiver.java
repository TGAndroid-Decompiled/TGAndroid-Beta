package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", wec.t0);
            if (!wec.q(intExtra)) {
                return;
            }
            ls7.l0.c(new yr7(ls7.n(intExtra), (byte) 0));
        }
    }
}
