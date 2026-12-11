package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", djc.t0);
            if (!djc.q(intExtra)) {
                return;
            }
            pw7.l0.b(new dw7(pw7.n(intExtra), (byte) 0));
        }
    }
}
