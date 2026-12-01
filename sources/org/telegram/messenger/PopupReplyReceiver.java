package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", yfc.t0);
            if (!yfc.q(intExtra)) {
                return;
            }
            lt7.l0.c(new ys7(lt7.n(intExtra), (byte) 0));
        }
    }
}
