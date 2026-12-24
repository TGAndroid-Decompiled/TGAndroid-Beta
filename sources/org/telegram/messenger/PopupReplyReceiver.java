package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", znc.t0);
            if (!znc.q(intExtra)) {
                return;
            }
            vy7.l0.b(new jy7(vy7.n(intExtra), (byte) 0));
        }
    }
}
