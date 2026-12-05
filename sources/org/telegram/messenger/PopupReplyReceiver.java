package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", nic.t0);
            if (!nic.q(intExtra)) {
                return;
            }
            qv7.l0.b(new dv7(qv7.n(intExtra), (byte) 0));
        }
    }
}
