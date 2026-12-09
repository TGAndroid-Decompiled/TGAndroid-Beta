package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", njc.t0);
            if (!njc.q(intExtra)) {
                return;
            }
            cx7.l0.b(new pw7(cx7.n(intExtra), (byte) 0));
        }
    }
}
