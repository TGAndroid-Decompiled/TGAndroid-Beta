package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", ilc.t0);
            if (!ilc.q(intExtra)) {
                return;
            }
            sx7.l0.b(new gx7(sx7.n(intExtra), (byte) 0));
        }
    }
}
