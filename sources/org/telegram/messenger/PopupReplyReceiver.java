package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", wkc.t0);
            if (!wkc.q(intExtra)) {
                return;
            }
            mx7.l0.b(new ax7(mx7.n(intExtra), (byte) 0));
        }
    }
}
