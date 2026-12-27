package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", mfe.w0);
            if (!mfe.q(intExtra)) {
                return;
            }
            c58.o0.b(new q48(c58.n(intExtra), (byte) 0));
        }
    }
}
