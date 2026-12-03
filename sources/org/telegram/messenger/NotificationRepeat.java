package org.telegram.messenger;

import android.app.IntentService;
import android.content.Intent;
public class NotificationRepeat extends IntentService {
    public static final int a = 0;

    public NotificationRepeat() {
        super("NotificationRepeat");
    }

    @Override
    public final void onHandleIntent(Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("currentAccount", xgc.t0);
            if (!xgc.q(intExtra)) {
                return;
            }
            ol.d3(new dx0(intExtra, (byte) 6));
        }
    }
}
