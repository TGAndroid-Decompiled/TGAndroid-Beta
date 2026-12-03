package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", xgc.t0);
            if (!xgc.q(intExtra)) {
                return;
            }
            eu7.l0.c(new rt7(eu7.n(intExtra), (byte) 0));
        }
    }
}
