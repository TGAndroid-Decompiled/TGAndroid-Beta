package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", aec.t0);
            if (!aec.q(intExtra)) {
                return;
            }
            nr7.l0.c(new ar7(nr7.n(intExtra), (byte) 0));
        }
    }
}
