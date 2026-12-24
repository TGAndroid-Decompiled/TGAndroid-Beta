package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", hwc.w0);
            if (!hwc.q(intExtra)) {
                return;
            }
            h58.o0.b(new v48(h58.n(intExtra), (byte) 0));
        }
    }
}
