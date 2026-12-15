package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", dlc.t0);
            if (!dlc.q(intExtra)) {
                return;
            }
            px7.l0.b(new dx7(px7.n(intExtra), (byte) 0));
        }
    }
}
