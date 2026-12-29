package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", t9f.w0);
            if (!t9f.q(intExtra)) {
                return;
            }
            dz7.o0.b(new ry7(dz7.n(intExtra), (byte) 0));
        }
    }
}
