package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", yuc.w0);
            if (!yuc.q(intExtra)) {
                return;
            }
            t48.o0.b(new h48(t48.n(intExtra), (byte) 0));
        }
    }
}
