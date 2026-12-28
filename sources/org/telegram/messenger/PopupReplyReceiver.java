package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", b6f.w0);
            if (!b6f.q(intExtra)) {
                return;
            }
            xx7.o0.b(new lx7(xx7.n(intExtra), (byte) 0));
        }
    }
}
