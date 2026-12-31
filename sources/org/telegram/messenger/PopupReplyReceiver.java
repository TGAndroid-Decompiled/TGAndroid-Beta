package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class PopupReplyReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            a.v();
            int intExtra = intent.getIntExtra("currentAccount", zhf.w0);
            if (!zhf.q(intExtra)) {
                return;
            }
            vu7.o0.b(new ju7(vu7.o(intExtra), (byte) 0));
        }
    }
}
