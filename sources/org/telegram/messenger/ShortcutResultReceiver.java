package org.telegram.messenger;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class ShortcutResultReceiver extends BroadcastReceiver {
    public static final int a = 0;

    @Override
    public final void onReceive(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("account", hwc.w0);
        kyc kycVar = (kyc) x57.e0(intExtra).s1.remove(intent.getStringExtra("req_id"));
        if (kycVar != null) {
            cn.g3(new iq0(kycVar, (byte) 12));
        }
    }
}
