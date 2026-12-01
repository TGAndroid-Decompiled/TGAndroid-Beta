package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", bgc.t0);
            if (!bgc.q(intExtra)) {
                return;
            }
            ot7.l0.c(new bt7(ot7.n(intExtra), (byte) 0));
        }
    }
}
