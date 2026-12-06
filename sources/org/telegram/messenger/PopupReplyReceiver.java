package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", uic.t0);
            if (!uic.q(intExtra)) {
                return;
            }
            xv7.l0.b(new kv7(xv7.n(intExtra), (byte) 0));
        }
    }
}
