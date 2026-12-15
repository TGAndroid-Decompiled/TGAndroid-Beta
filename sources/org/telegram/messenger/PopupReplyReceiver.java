package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", glc.t0);
            if (!glc.q(intExtra)) {
                return;
            }
            qx7.l0.b(new ex7(qx7.n(intExtra), (byte) 0));
        }
    }
}
