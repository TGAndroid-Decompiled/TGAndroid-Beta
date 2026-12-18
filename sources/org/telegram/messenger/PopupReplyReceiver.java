package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", ztc.w0);
            if (!ztc.q(intExtra)) {
                return;
            }
            t38.o0.b(new h38(t38.n(intExtra), (byte) 0));
        }
    }
}
