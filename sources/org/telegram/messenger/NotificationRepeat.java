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
            int intExtra = intent.getIntExtra("currentAccount", yfc.t0);
            if (!yfc.q(intExtra)) {
                return;
            }
            gl.d3(new rw0(intExtra, (byte) 6));
        }
    }
}
